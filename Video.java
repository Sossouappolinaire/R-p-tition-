package com.example.syllabes;

import android.content.*;
import android.graphics.*;
import android.media.*;
import android.net.Uri;
import android.os.*;
import android.provider.MediaStore;
import android.speech.tts.*;
import java.io.*;
import java.nio.*;
import java.util.*;
import java.util.concurrent.*;

/** Fabrique un MP4 (images dessinées + voix de synthèse). Android 10 ou plus. */
class Video {
    static final int L = 480, H = 848, FPS = 5;

    static class Diapo {
        final String grand, texte, parle;
        Diapo(String g, String t, String p) { grand = g; texte = t; parle = p; }
    }
    static class Morceau { byte[] d; long t; int drapeaux; }
    static class Piste { MediaFormat format; List<Morceau> morceaux = new ArrayList<>(); }
    interface Source { int remplir(MediaCodec c, int index, int n) throws Exception; long temps(int n); }

    private static int frequence = 22050, canaux = 1;

    static void creer(Context ctx, TextToSpeech tts, String nom, List<Diapo> diapos, boolean fille) throws Exception {
        // 1. la voix de chaque diapo
        ConcurrentHashMap<String, CountDownLatch> attentes = new ConcurrentHashMap<>();
        tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            public void onStart(String id) {}
            public void onDone(String id) { fin(id); }
            public void onError(String id) { fin(id); }
            void fin(String id) { CountDownLatch c = attentes.get(id); if (c != null) c.countDown(); }
        });
        ByteArrayOutputStream son = new ByteArrayOutputStream();
        List<Integer> images = new ArrayList<>(); // dernière image de chaque diapo
        for (int i = 0; i < diapos.size(); i++) {
            String id = "video" + i;
            File f = new File(ctx.getCacheDir(), id + ".wav");
            f.delete();
            CountDownLatch c = new CountDownLatch(1);
            attentes.put(id, c);
            tts.synthesizeToFile(diapos.get(i).parle, null, f, id);
            if (!c.await(30, TimeUnit.SECONDS) || f.length() < 100) throw new IOException("la voix n'a pas répondu");
            son.write(lireWav(f));
            son.write(new byte[frequence * canaux * 2]); // 1 s pour répéter
            images.add((int) Math.ceil(son.size() * (double) FPS / (frequence * canaux * 2)));
            f.delete();
        }
        byte[] pcm = son.toByteArray();

        // 2. les images
        MediaFormat fv = MediaFormat.createVideoFormat("video/avc", L, H);
        fv.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible);
        fv.setInteger(MediaFormat.KEY_BIT_RATE, 1000000);
        fv.setInteger(MediaFormat.KEY_FRAME_RATE, FPS);
        fv.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 2);
        int total = images.get(images.size() - 1);
        Piste video = encoder(fv, new Source() {
            int diapo = 0, dessinee = -1;
            int[] px = new int[L * H];
            public long temps(int n) { return n * 1000000L / FPS; }
            public int remplir(MediaCodec c, int index, int n) {
                if (n >= total) return -1;
                while (n >= images.get(diapo)) diapo++;
                // la bouche suit le volume de la voix
                int debut = (int) ((long) n * frequence / FPS) * canaux * 2, fort = 0;
                for (int i = debut; i + 1 < Math.min(pcm.length, debut + frequence * canaux * 2 / FPS); i += 2)
                    fort = Math.max(fort, Math.abs((short) ((pcm[i] & 255) | (pcm[i + 1] << 8))));
                boolean bouche = fort > 1500 && n % 2 == 0;
                int cle = diapo * 2 + (bouche ? 1 : 0);
                if (dessinee != cle) { dessiner(diapos.get(diapo), px, bouche, fille); dessinee = cle; }
                copier(px, c.getInputImage(index));
                return L * H * 3 / 2;
            }
        });

        // 3. le son
        MediaFormat fa = MediaFormat.createAudioFormat("audio/mp4a-latm", frequence, canaux);
        fa.setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC);
        fa.setInteger(MediaFormat.KEY_BIT_RATE, 64000);
        Piste audio = encoder(fa, new Source() {
            int lu = 0;
            long debut = 0;
            public long temps(int n) { return debut; }
            public int remplir(MediaCodec c, int index, int n) {
                if (lu >= pcm.length) return -1;
                ByteBuffer b = c.getInputBuffer(index);
                b.clear();
                int taille = Math.min(Math.min(b.capacity(), 4096), pcm.length - lu);
                b.put(pcm, lu, taille);
                debut = lu * 1000000L / (frequence * canaux * 2);
                lu += taille;
                return taille;
            }
        });

        // 4. le fichier Movies/repeti'k
        ContentValues v = new ContentValues();
        v.put(MediaStore.Video.Media.DISPLAY_NAME, nom + "_" + System.currentTimeMillis() + ".mp4");
        v.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");
        v.put(MediaStore.Video.Media.RELATIVE_PATH, "Movies/repeti'k");
        v.put(MediaStore.Video.Media.IS_PENDING, 1);
        ContentResolver r = ctx.getContentResolver();
        Uri uri = r.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, v);
        try (ParcelFileDescriptor fd = r.openFileDescriptor(uri, "rw")) {
            MediaMuxer m = new MediaMuxer(fd.getFileDescriptor(), MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
            int pv = m.addTrack(video.format), pa = m.addTrack(audio.format);
            m.start();
            ecrire(m, pv, video);
            ecrire(m, pa, audio);
            m.stop();
            m.release();
        } catch (Exception e) {
            r.delete(uri, null, null);
            throw e;
        }
        v.clear();
        v.put(MediaStore.Video.Media.IS_PENDING, 0);
        r.update(uri, v, null, null);
    }

    private static byte[] lireWav(File f) throws IOException {
        byte[] d = new byte[(int) f.length()];
        try (DataInputStream in = new DataInputStream(new FileInputStream(f))) { in.readFully(d); }
        ByteBuffer b = ByteBuffer.wrap(d).order(ByteOrder.LITTLE_ENDIAN);
        int p = 12;
        while (p + 8 <= d.length) {
            String type = new String(d, p, 4);
            int taille = b.getInt(p + 4);
            if (type.equals("fmt ")) {
                canaux = b.getShort(p + 10);
                frequence = b.getInt(p + 12);
                if (b.getShort(p + 22) != 16) throw new IOException("format de voix non pris en charge");
            }
            if (type.equals("data")) {
                if (taille <= 0 || taille > d.length - p - 8) taille = d.length - p - 8;
                return Arrays.copyOfRange(d, p + 8, p + 8 + taille);
            }
            p += 8 + taille + (taille & 1);
        }
        throw new IOException("fichier voix illisible");
    }

    private static void dessiner(Diapo d, int[] px, boolean bouche, boolean fille) {
        Bitmap bm = Bitmap.createBitmap(L, H, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bm);
        c.drawColor(0xFF6A1BB1);
        c.translate(0, 104);
        c.clipRect(0, 0, L, 640);
        Dessin.scene(c, d.grand, d.texte, bouche, fille);
        bm.getPixels(px, 0, L, 0, 0, L, H);
        bm.recycle();
    }

    private static void copier(int[] px, Image img) {
        Image.Plane[] pl = img.getPlanes();
        for (int k = 0; k < 3; k++) {
            ByteBuffer b = pl[k].getBuffer();
            int pas = k == 0 ? 1 : 2;
            for (int y = 0; y < H / pas; y++)
                for (int x = 0; x < L / pas; x++) {
                    int c = px[y * pas * L + x * pas];
                    int r = (c >> 16) & 255, g = (c >> 8) & 255, bl = c & 255;
                    int val = k == 0 ? ((66 * r + 129 * g + 25 * bl + 128) >> 8) + 16
                        : k == 1 ? ((-38 * r - 74 * g + 112 * bl + 128) >> 8) + 128
                        : ((112 * r - 94 * g - 18 * bl + 128) >> 8) + 128;
                    b.put(y * pl[k].getRowStride() + x * pl[k].getPixelStride(), (byte) val);
                }
        }
    }

    private static Piste encoder(MediaFormat f, Source s) throws Exception {
        MediaCodec c = MediaCodec.createEncoderByType(f.getString(MediaFormat.KEY_MIME));
        Piste piste = new Piste();
        try {
            c.configure(f, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            c.start();
            MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
            boolean fini = false;
            int n = 0;
            while (true) {
                if (!fini) {
                    int i = c.dequeueInputBuffer(10000);
                    if (i >= 0) {
                        int taille = s.remplir(c, i, n);
                        fini = taille < 0;
                        c.queueInputBuffer(i, 0, Math.max(taille, 0), s.temps(n),
                            fini ? MediaCodec.BUFFER_FLAG_END_OF_STREAM : 0);
                        n++;
                    }
                }
                int o = c.dequeueOutputBuffer(info, 10000);
                if (o == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) piste.format = c.getOutputFormat();
                if (o < 0) continue;
                if (info.size > 0 && (info.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0) {
                    Morceau m = new Morceau();
                    m.d = new byte[info.size];
                    ByteBuffer b = c.getOutputBuffer(o);
                    b.position(info.offset);
                    b.get(m.d);
                    m.t = info.presentationTimeUs;
                    m.drapeaux = info.flags & MediaCodec.BUFFER_FLAG_KEY_FRAME;
                    piste.morceaux.add(m);
                }
                c.releaseOutputBuffer(o, false);
                if ((info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) return piste;
            }
        } finally {
            c.release();
        }
    }

    private static void ecrire(MediaMuxer m, int numero, Piste p) {
        MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
        for (Morceau x : p.morceaux) {
            info.set(0, x.d.length, x.t, x.drapeaux);
            m.writeSampleData(numero, ByteBuffer.wrap(x.d), info);
        }
    }
}
