package com.example.syllabes;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity implements TextToSpeech.OnInitListener {
    static final int VIOLET = 0xFF6A1BB1, ORANGE = 0xFFFFA000, VERT = 0xFF2E7D32, BLEU = 0xFF1565C0;
    private TextToSpeech tts;
    private boolean voixPrete;
    private LinearLayout page;
    private final Random hasard = new Random();
    private int score;
    private int lecon;
    private int partie; // 0 syllabes, 1 mots, 2 phrases, 3 et 4 par classe, 5 leçons CI, 6 écriture, 7 mon manuel, 8 lecture
    private int classe;
    private ProgressBar barre;
    private android.content.SharedPreferences memoire;
    private boolean enMenu = true;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        memoire = getSharedPreferences("progres", MODE_PRIVATE);
        tts = new TextToSpeech(this, this);
        menu();
    }

    @Override public void onInit(int statut) {
        if (statut != TextToSpeech.SUCCESS) return;
        int r = tts.setLanguage(Locale.FRANCE);
        voixPrete = r >= TextToSpeech.LANG_AVAILABLE;
        tts.setSpeechRate(0.8f);
        tts.setPitch(memoire.getFloat("ton", 1.6f));
        if (!voixPrete) {
            Toast.makeText(this, "Téléchargez la voix française, puis rouvrez l'application", Toast.LENGTH_LONG).show();
            try {
                startActivity(new android.content.Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA));
            } catch (android.content.ActivityNotFoundException e) {
                Toast.makeText(this, "Ouvrez Paramètres > Synthèse vocale", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void dire(String s) {
        if (voixPrete) tts.speak(s, TextToSpeech.QUEUE_FLUSH, null, "x");
    }

    private void nouvellePage(String titre) {
        enMenu = false;
        lecon++;
        if (tts != null) tts.stop();
        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(24, 48, 24, 24);
        ScrollView s = new ScrollView(this);
        s.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
            new int[]{0xFFD9F1FF, 0xFFF6E6FF, 0xFFFFF3D6}));
        s.setFitsSystemWindows(true);
        s.addView(page);
        setContentView(s);
        page.setAlpha(0);
        page.setTranslationY(80);
        page.animate().alpha(1).translationY(0).setDuration(400).start();
        texte(titre, 30, VIOLET);
    }

    private TextView texte(String s, int taille, int couleur) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(taille);
        t.setTextColor(couleur);
        t.setGravity(Gravity.CENTER);
        t.setPadding(8, 16, 8, 16);
        page.addView(t);
        return t;
    }

    private Button bouton(ViewGroupe parent, String s, int couleur, View.OnClickListener action) {
        Button b = new Button(this);
        b.setText(s);
        b.setAllCaps(false);
        b.setTextSize(24);
        b.setTextColor(Color.WHITE);
        GradientDrawable fond = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
            new int[]{eclaircir(couleur), couleur});
        fond.setCornerRadius(40);
        b.setBackground(fond);
        b.setElevation(12);
        b.setStateListAnimator(null);
        b.setOnTouchListener((v, e) -> {
            float taille = e.getAction() == android.view.MotionEvent.ACTION_DOWN ? 0.9f : 1f;
            if (e.getAction() != android.view.MotionEvent.ACTION_MOVE)
                v.animate().scaleX(taille).scaleY(taille).setDuration(100).start();
            return false;
        });
        b.setOnClickListener(action);
        LinearLayout.LayoutParams p = parent.horizontal
            ? new LinearLayout.LayoutParams(0, 180, 1)
            : new LinearLayout.LayoutParams(-1, 200);
        p.setMargins(8, 12, 8, 12);
        parent.vue.addView(b, p);
        return b;
    }

    static class ViewGroupe {
        final LinearLayout vue; final boolean horizontal;
        ViewGroupe(LinearLayout v, boolean h) { vue = v; horizontal = h; }
    }

    private ViewGroupe colonne() { return new ViewGroupe(page, false); }

    private ViewGroupe ligne() {
        LinearLayout l = new LinearLayout(this);
        page.addView(l, new LinearLayout.LayoutParams(-1, -2));
        return new ViewGroupe(l, true);
    }

    private void sauter(View v) {
        v.setScaleX(0.2f);
        v.setScaleY(0.2f);
        v.animate().scaleX(1).scaleY(1).setDuration(700).setInterpolator(new BounceInterpolator()).start();
    }

    private int eclaircir(int c) {
        return Color.rgb((Color.red(c) + 255) / 2, (Color.green(c) + 255) / 2, (Color.blue(c) + 255) / 2);
    }

    private ProgressBar progression(int max, int valeur) {
        ProgressBar p = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        p.setMax(max);
        p.setProgress(valeur);
        p.setScaleY(3);
        p.setProgressTintList(android.content.res.ColorStateList.valueOf(VERT));
        page.addView(p, new LinearLayout.LayoutParams(-1, 60));
        return p;
    }

    private void voix(float ton, String phrase) {
        memoire.edit().putFloat("ton", ton).apply();
        tts.setPitch(ton);
        menu();
        dire(phrase);
    }

    private void confettis() {
        android.widget.FrameLayout ecran = findViewById(android.R.id.content);
        String[] formes = {"🎉", "⭐", "🎈", "✨"};
        for (int i = 0; i < 30; i++) {
            TextView t = new TextView(this);
            t.setText(formes[i % 4]);
            t.setTextSize(30);
            ecran.addView(t, new android.widget.FrameLayout.LayoutParams(-2, -2));
            t.setX(hasard.nextInt(Math.max(1, ecran.getWidth())));
            t.setY(-150);
            t.animate().y(ecran.getHeight()).rotation(360).setStartDelay(hasard.nextInt(800))
                .setDuration(2000).withEndAction(() -> ecran.removeView(t)).start();
        }
    }

    private int apprises() {
        int n = 0;
        for (int i = 0; i < 26; i++) if (memoire.getBoolean("l" + i, false)) n++;
        return n;
    }

    private void menu() {
        nouvellePage("🎒 J'apprends !");
        enMenu = true;
        sauter(texte("👧🏾📚👦🏾", 60, VIOLET));
        texte("⭐ Lettres apprises : " + apprises() + " / 26", 22, VIOLET);
        progression(26, apprises());
        boolean fille = memoire.getFloat("ton", 1.6f) > 1.45f;
        ViewGroupe voixLigne = ligne();
        bouton(voixLigne, (fille ? "✅ " : "") + "👧 Fille", 0xFFD81B60, v -> voix(1.6f, "Bonjour, je suis la voix de fille"));
        bouton(voixLigne, (fille ? "" : "✅ ") + "👦 Garçon", BLEU, v -> voix(1.3f, "Bonjour, je suis la voix de garçon"));
        bouton(colonne(), "🎓 Lire par classe", 0xFF00897B, v -> classes());
        bouton(colonne(), "🔤 Les syllabes", ORANGE, v -> { partie = 0; lettres(); });
        bouton(colonne(), "📖 Lire les mots", VIOLET, v -> { partie = 1; lire(-1); });
        bouton(colonne(), "💬 Lire les phrases", 0xFFC62828, v -> { partie = 2; lire(-1); });
        bouton(colonne(), "📘 Les manuels", BLEU, v -> manuels());
        bouton(colonne(), "⛅ La météo du Bénin", ORANGE, v -> maPosition());
        bouton(colonne(), "🔢 Calculs CI au CM2", 0xFF00897B, v -> calculsCI());
        bouton(colonne(), "➕ L'addition", VERT, v -> { score = 0; calcul(true); });
        bouton(colonne(), "➖ La soustraction", BLEU, v -> { score = 0; calcul(false); });
    }

    static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    static final String[] NOMS = ("a,bé,cé,dé,eux,effe,gé,ache,i,ji,ka,elle,emme,enne,o,pé,ku,erre,esse,té,u,vé,"
        + "double vé,ixe,i grec,zède").split(",");
    static final String[] EXEMPLES = ("avion:✈️,banane:🍌,carotte:🥕,dauphin:🐬,escargot:🐌,fraise:🍓,gâteau:🎂,hibou:🦉,"
        + "igloo:🧊,jupe:👗,kangourou:🦘,lion:🦁,mouton:🐑,nid:🪺,orange:🍊,poisson:🐟,quille:🎳,renard:🦊,soleil:☀️,"
        + "tortue:🐢,usine:🏭,vache:🐄,wagon:🚃,xylophone:🎶,yaourt:🥛,zèbre:🦓").split(",");

    // syllabe=son
    private String[] liste(char c) {
        switch (c) {
            case 'a': return "ai=è,au=o,an=an,am=an".split(",");
            case 'e': return "eu=eux,eau=o,en=an,ei=è,er=é".split(",");
            case 'i': return "in=hein,im=hein,il=il,ir=ir".split(",");
            case 'o': return "ou=ou,oi=oie,on=on,om=on,or=or".split(",");
            case 'u': return "un=un,ui=ui,ur=ur,ul=ul".split(",");
            case 'q': return "qua=ka,que=keu,qui=ki,quo=ko".split(",");
            case 'c': return "ca=ka,ce=seu,ci=si,co=ko,cu=ku,cé=sé".split(",");
            case 'g': return "ga=ga,ge=jeu,gi=ji,go=go,gu=gu,gé=jé".split(",");
            case 'h': return "ha=a,he=eux,hi=i,ho=o,hu=u,hé=é".split(",");
            case 'x': return "xa=ksa,xe=kseu,xi=ksi,xo=kso,xu=ksu,xé=ksé".split(",");
            case 'w': return "wa=oua,we=oueu,wi=oui,wo=ouo".split(",");
            default:
                String[] v = {"a", "e", "i", "o", "u", "é"};
                String[] r = new String[v.length];
                for (int i = 0; i < v.length; i++)
                    r[i] = c + v[i] + "=" + c + (v[i].equals("e") ? "eu" : v[i]);
                return r;
        }
    }

    private void lettres() {
        nouvellePage("Choisis une lettre");
        ViewGroupe l = null;
        for (int i = 0; i < 26; i++) {
            if (i % 4 == 0) l = ligne();
            final int n = i;
            char c = ALPHABET.charAt(i);
            boolean su = memoire.getBoolean("l" + i, false);
            bouton(l, (su ? "⭐" : "") + Character.toUpperCase(c) + c, su ? VERT : VIOLET, v -> { if (partie == 0) syllabes(n); else lire(n); });
        }
        bouton(colonne(), "⬅ Retour", ORANGE, v -> menu());
    }

    private boolean fille() { return memoire.getFloat("ton", 1.6f) > 1.45f; }

    /** Le dessin animé : la bouche bouge quand la voix parle. */
    private class Scene extends View {
        String image = "", texte = "";
        Scene() {
            super(MainActivity.this);
            page.addView(this, new LinearLayout.LayoutParams(-1, getResources().getDisplayMetrics().widthPixels * 4 / 3 - 64));
        }
        void montrer(String i, String t) { image = i; texte = t; invalidate(); }
        @Override protected void onDraw(android.graphics.Canvas c) {
            float k = Math.min(getWidth() / 480f, getHeight() / 640f);
            c.translate((getWidth() - 480 * k) / 2, 0);
            c.scale(k, k);
            c.clipRect(0, 0, 480, 640);
            boolean bouche = tts.isSpeaking() && System.currentTimeMillis() / 180 % 2 == 0;
            Dessin.scene(c, image, texte, bouche, fille());
            postInvalidateDelayed(180);
        }
    }

    // chaque élément : image, texte affiché, texte prononcé
    private List<Video.Diapo> contenu(int n) {
        List<Video.Diapo> d = new ArrayList<>();
        if (partie == 0) {
            for (String entree : liste(ALPHABET.charAt(n))) {
                String[] p = entree.split("=");
                StringBuilder ecrit = new StringBuilder(), parle = new StringBuilder();
                for (char x : p[0].toCharArray()) {
                    if (ecrit.length() > 0) ecrit.append(" + ");
                    ecrit.append(x);
                    parle.append(x == 'é' ? "é" : NOMS[ALPHABET.indexOf(x)]).append(", ");
                }
                d.add(new Video.Diapo(EXEMPLES[n].split(":")[1], ecrit + " = " + p[0], parle + " ça fait, " + p[1]));
            }
        } else if (partie == 1) {
            for (String entree : String.join(",", Mots.LISTE).split(",")) {
                String[] m = entree.split(":");
                String entier = m[0].replace("-", "");
                d.add(new Video.Diapo(m[1], m[0] + " " + entier, m[0].replace("-", ", ") + ". " + entier));
            }
        } else if (partie == 5) {
            String[] t = LeconsCI.LISTE[n].split(";");
            d.add(new Video.Diapo("👂", t[0], "Écoute. " + t[0]));
            for (String syllabe : t[1].split(" "))
                d.add(new Video.Diapo("🔤", syllabe, syllabe));
            for (String mot : t[2].split(" ")) {
                String entier = mot.replace("-", "");
                d.add(new Video.Diapo("📗", mot, mot.replace("-", ", ") + ". " + entier));
            }
            for (String phrase : t[3].split("\\|"))
                d.add(new Video.Diapo("📖", phrase.replace("-", ""), phrase.replace("-", "")));
        } else if (partie == 3) {
            String[] t = Classes.MOTS[classe][n].split(":");
            for (String mot : t[2].split(" ")) {
                String entier = mot.replace("-", "");
                // ces noms propres gardent leurs traits d'union
                if (entier.equals("PortoNovo")) entier = "Porto-Novo";
                d.add(new Video.Diapo(t[1], mot + " " + entier, mot.replace("-", ", ") + ". " + entier));
            }
        } else if (partie == 7) {
            for (String ligne : memoire.getString("manuel" + classe, "").split("(?<=[.!?…])\\s+|\\n+"))
                if (!ligne.trim().isEmpty()) d.add(new Video.Diapo("📘", ligne.trim(), ligne.trim()));
        } else if (partie == 8) {
            for (String ligne : Lectures.TEXTES[classe][n].split("\\|"))
                d.add(new Video.Diapo("📖", ligne, ligne));
        } else if (partie == 6) {
            for (String ligne : Ecriture.TEXTES[classe][n].split("\\|"))
                d.add(new Video.Diapo("✏️", ligne, ligne));
        } else if (partie == 4) {
            for (String phrase : Classes.PHRASES[classe][n].split("\\|"))
                d.add(new Video.Diapo("📖", phrase, phrase));
        } else {
            for (String entree : String.join("|", Phrases.LISTE).split("\\|")) {
                String[] m = entree.split(":");
                d.add(new Video.Diapo(m[1], m[0], m[0]));
            }
        }
        return d;
    }

    private void syllabes(int n) { lire(n); }

    private void classes() {
        nouvellePage("Choisis ta classe");
        bouton(colonne(), "📘 CI : les 34 leçons", 0xFF00897B, v -> leconsCI());
        for (int i = 0; i < Classes.NOMS.length; i++) {
            final int k = i;
            bouton(colonne(), "🎓 " + Classes.NOMS[i], VIOLET, v -> { classe = k; themes(); });
        }
        bouton(colonne(), "⬅ Retour", ORANGE, v -> menu());
    }

    private void departements() {
        nouvellePage("Météo du Bénin");
        bouton(colonne(), "📍 Ma position", VERT, v -> maPosition());
        for (int i = 0; i < Meteo.LIEUX.length; i++) {
            final int k = i;
            bouton(colonne(), Meteo.LIEUX[i][0], BLEU, v -> communes(k));
        }
        bouton(colonne(), "⬅ Menu", ORANGE, v -> menu());
    }

    private void communes(int k) {
        nouvellePage(Meteo.LIEUX[k][0]);
        for (String ville : Meteo.COMMUNES[k].split(",")) {
            bouton(colonne(), ville, BLEU, v -> meteo(ville, null, null));
        }
        bouton(colonne(), "⬅ Départements", ORANGE, v -> departements());
    }

    // ville == null : le nom est cherché à partir de la position
    private void meteo(String ville, String latitude, String longitude) {
        nouvellePage("Météo");
        TextView resultat = texte("Chargement…", 22, VIOLET);
        final String[] parle = {""};
        bouton(colonne(), "🔊 Écouter", VERT, v -> dire(parle[0]));
        bouton(colonne(), "🔄 Actualiser", BLEU, v -> meteo(ville, latitude, longitude));
        bouton(colonne(), "🗺 Départements", ORANGE, v -> departements());
        bouton(colonne(), "⬅ Menu", VIOLET, v -> menu());
        texte("Données : Open-Meteo.com", 14, VIOLET);
        Button cloche = bouton(colonne(), MeteoJob.active(this) ? "🔕 Retirer la notification" : "🔔 Mettre en notification", 0xFF00897B, null);
        final String[] choix = new String[3]; // nom, latitude, longitude
        final String[][] derniere = {null};
        cloche.setOnClickListener(v -> {
            if (MeteoJob.active(this)) {
                MeteoJob.arreter(this);
                cloche.setText("🔔 Mettre en notification");
                return;
            }
            if (derniere[0] == null) { Toast.makeText(this, "Attendez la météo", Toast.LENGTH_SHORT).show(); return; }
            if (android.os.Build.VERSION.SDK_INT >= 33 && checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                    != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 8);
                return;
            }
            MeteoJob.activer(this, choix[0], choix[1], choix[2]);
            MeteoJob.montrer(this, choix[0], derniere[0]);
            cloche.setText("🔕 Retirer la notification");
        });
        final int numero = lecon;
        new Thread(() -> {
            String nom = ville != null ? ville : nomVille(Double.parseDouble(latitude), Double.parseDouble(longitude));
            String[] m;
            try {
                String[] point = latitude != null ? new String[]{latitude, longitude} : Meteo.situer(nom);
                m = Meteo.charger(nom, point[0], point[1]);
                choix[0] = nom;
                choix[1] = point[0];
                choix[2] = point[1];
                m[0] = "📍 " + nom + "\n" + m[0];
            } catch (Exception e) {
                m = new String[]{"Météo indisponible. Vérifiez la connexion internet.", "Météo indisponible"};
            }
            final String[] recu = m;
            final boolean reussi = choix[0] != null;
            runOnUiThread(() -> {
                if (isDestroyed() || numero != lecon) return;
                resultat.setText(recu[0]);
                if (reussi) {
                    // la notification suit la dernière ville consultée
                    String[] sansVille = {recu[0].substring(recu[0].indexOf('\n') + 1), recu[1]};
                    derniere[0] = sansVille;
                    if (MeteoJob.active(this)) {
                        MeteoJob.activer(this, choix[0], choix[1], choix[2]);
                        MeteoJob.montrer(this, choix[0], sansVille);
                    }
                }
                parle[0] = recu[1];
                dire(recu[1]);
            });
        }).start();
    }

    private String nomVille(double latitude, double longitude) {
        try {
            List<android.location.Address> a = new android.location.Geocoder(this, Locale.FRANCE)
                .getFromLocation(latitude, longitude, 1);
            if (a != null && !a.isEmpty() && a.get(0).getLocality() != null) return a.get(0).getLocality();
        } catch (Exception e) {
            android.util.Log.w("meteo", e);
        }
        return "votre position";
    }

    private boolean attendReglages;

    private void maPosition() {
        if (checkSelfPermission(android.Manifest.permission.ACCESS_COARSE_LOCATION)
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION,
                android.Manifest.permission.ACCESS_COARSE_LOCATION}, 7);
            return;
        }
        android.location.LocationManager gestion = (android.location.LocationManager) getSystemService(LOCATION_SERVICE);
        String source = gestion.isProviderEnabled(android.location.LocationManager.NETWORK_PROVIDER)
            ? android.location.LocationManager.NETWORK_PROVIDER
            : gestion.isProviderEnabled(android.location.LocationManager.GPS_PROVIDER)
            ? android.location.LocationManager.GPS_PROVIDER : null;
        if (source == null) {
            new android.app.AlertDialog.Builder(this)
                .setMessage("Activez la localisation pour voir la météo de votre ville.")
                .setPositiveButton("Activer", (d, w) -> {
                    attendReglages = true;
                    startActivity(new android.content.Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS));
                })
                .setNegativeButton("Choisir un département", (d, w) -> departements())
                .show();
            return;
        }
        nouvellePage("Recherche de votre position…");
        bouton(colonne(), "🗺 Choisir un département", ORANGE, v -> departements());
        final int numero = lecon;
        try {
            android.location.Location connue = gestion.getLastKnownLocation(source);
            if (connue != null && System.currentTimeMillis() - connue.getTime() < 30 * 60000) {
                meteoIci(connue);
                return;
            }
            android.location.LocationListener ecoute = new android.location.LocationListener() {
                @Override public void onLocationChanged(android.location.Location lieu) {
                    if (numero == lecon) meteoIci(lieu);
                }
                @Override public void onStatusChanged(String s, int i, Bundle b) { }
                @Override public void onProviderEnabled(String s) { }
                @Override public void onProviderDisabled(String s) { }
            };
            gestion.requestSingleUpdate(source, ecoute, getMainLooper());
            page.postDelayed(() -> {
                if (numero != lecon) return;
                gestion.removeUpdates(ecoute);
                Toast.makeText(this, "Position introuvable", Toast.LENGTH_LONG).show();
                departements();
            }, 20000);
        } catch (SecurityException e) {
            departements();
        }
    }

    private void meteoIci(android.location.Location lieu) {
        meteo(null, String.format(Locale.US, "%.2f", lieu.getLatitude()),
            String.format(Locale.US, "%.2f", lieu.getLongitude()));
    }

    @Override public void onRequestPermissionsResult(int code, String[] noms, int[] reponses) {
        if (code == 8 && reponses.length > 0 && reponses[0] == android.content.pm.PackageManager.PERMISSION_GRANTED)
            Toast.makeText(this, "Touchez encore 🔔 pour activer", Toast.LENGTH_LONG).show();
        if (code != 7) return;
        if (checkSelfPermission(android.Manifest.permission.ACCESS_COARSE_LOCATION)
                == android.content.pm.PackageManager.PERMISSION_GRANTED) maPosition();
        else departements();
    }

    @Override protected void onResume() {
        super.onResume();
        if (attendReglages) {
            attendReglages = false;
            maPosition();
        }
    }

    private void manuels() {
        nouvellePage("Les manuels");
        for (int i = 0; i < Classes.NOMS.length; i++) {
            final int k = i;
            String action = fichierManuel(k).exists() ? "📕 Ouvrir " : k == 3 || k == 4 ? "🌐 Site INFRE " : "⬇ Télécharger ";
            bouton(colonne(), action + Classes.NOMS[k], VIOLET, v -> { classe = k; ouvrirManuel(); });
            bouton(colonne(), "📂 Mon PDF " + Classes.NOMS[k], ORANGE, v -> { classe = k; choisirPdf(); });
        }
        bouton(colonne(), "⬅ Menu", BLEU, v -> menu());
    }

    private void leconsCI() {
        nouvellePage("Leçons du CI");
        ViewGroupe l = null;
        for (int i = 0; i < LeconsCI.LISTE.length; i++) {
            if (i % 3 == 0) l = ligne();
            final int k = i;
            bouton(l, (i + 1) + ". " + LeconsCI.LISTE[i].split(";")[0], VIOLET, v -> { partie = 5; lire(k); });
        }
        bouton(colonne(), "⬅ Classes", ORANGE, v -> classes());
    }

    private void themes() {
        nouvellePage("Lecture " + Classes.NOMS[classe]);
        texte("Les mots", 26, VIOLET);
        for (int i = 0; i < Classes.MOTS[classe].length; i++) {
            final int k = i;
            String[] t = Classes.MOTS[classe][i].split(":");
            bouton(colonne(), t[1] + " " + t[0], ORANGE, v -> { partie = 3; lire(k); });
        }
        texte("Les phrases", 26, VIOLET);
        for (int i = 0; i < Classes.PHRASES[classe].length; i++) {
            final int k = i;
            bouton(colonne(), "💬 Lecture " + (i + 1), VERT, v -> { partie = 4; lire(k); });
        }
        texte("📚 Textes de lecture", 26, VIOLET);
        for (int i = 0; i < Lectures.TEXTES[classe].length; i++) {
            final int k = i;
            bouton(colonne(), "📖 " + Lectures.TEXTES[classe][i].split("\\|")[0], 0xFFC62828, v -> { partie = 8; lire(k); });
        }
        bouton(colonne(), "📘 Mon manuel", 0xFF00897B, v -> monManuel());
        bouton(colonne(), fichierManuel(classe).exists() ? "📕 Ouvrir le manuel" : classe == 3 || classe == 4 ? "🌐 Site de l'INFRE" : "⬇ Télécharger le manuel", BLEU, v -> ouvrirManuel());
        bouton(colonne(), "📂 Ajouter mon PDF", ORANGE, v -> choisirPdf());
        texte("✍️ L'écriture", 26, VIOLET);
        for (int i = 0; i < Ecriture.TEXTES[classe].length; i++) {
            final int k = i;
            String[] t = Classes.MOTS[classe][i].split(":");
            bouton(colonne(), "✏️ " + t[0], BLEU, v -> { partie = 6; lire(k); });
        }
        bouton(colonne(), "⬅ Classes", VIOLET, v -> classes());
    }

    private void monManuel() {
        nouvellePage("Mon manuel " + Classes.NOMS[classe]);
        texte("Écris le texte étudié en classe", 20, VIOLET);
        EditText saisie = new EditText(this);
        saisie.setMinLines(8);
        saisie.setGravity(Gravity.TOP);
        saisie.setText(memoire.getString("manuel" + classe, ""));
        page.addView(saisie, new LinearLayout.LayoutParams(-1, -2));
        bouton(colonne(), "▶ Enregistrer et lire", VERT, v -> {
            String t = saisie.getText().toString().trim();
            memoire.edit().putString("manuel" + classe, t).apply();
            if (t.isEmpty()) { Toast.makeText(this, "Écris d'abord un texte", Toast.LENGTH_SHORT).show(); return; }
            partie = 7;
            lire(0);
        });
        bouton(colonne(), "⬅ Retour", VIOLET, v -> themes());
    }

    private java.io.File fichierManuel(int k) {
        return new java.io.File(getFilesDir(), "manuel_" + Classes.NOMS[k] + ".pdf");
    }

    private void ouvrirManuel() {
        if (fichierManuel(classe).exists()) { voirManuel(classe, 0); return; }
        String adresse = Lectures.MANUELS[classe];
        if (!adresse.contains("?file=")) {
            // pas de fichier connu (CE2, CM1) : on ouvre le site
            try {
                startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(adresse)));
            } catch (android.content.ActivityNotFoundException e) {
                Toast.makeText(this, "Aucun navigateur trouvé", Toast.LENGTH_LONG).show();
            }
            return;
        }
        enregistrerPdf(classe, () -> new java.net.URL(adresse).openStream());
    }

    private void choisirPdf() {
        android.content.Intent i = new android.content.Intent(android.content.Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(android.content.Intent.CATEGORY_OPENABLE);
        i.setType("application/pdf");
        startActivityForResult(i, 100 + classe);
    }

    @Override protected void onActivityResult(int code, int resultat, android.content.Intent donnees) {
        super.onActivityResult(code, resultat, donnees);
        if (resultat != RESULT_OK || donnees == null || code < 100 || code >= 100 + Classes.NOMS.length) return;
        android.net.Uri uri = donnees.getData();
        enregistrerPdf(code - 100, () -> getContentResolver().openInputStream(uri));
    }

    private interface Origine { java.io.InputStream ouvrir() throws Exception; }

    // copie le PDF dans l'application, puis l'ouvre
    private void enregistrerPdf(int k, Origine origine) {
        android.app.AlertDialog attente = new android.app.AlertDialog.Builder(this)
            .setMessage("Enregistrement du manuel, patientez…").setCancelable(false).show();
        new Thread(() -> {
            java.io.File temporaire = new java.io.File(getFilesDir(), "manuel.tmp");
            boolean ok = false;
            try (java.io.InputStream entree = origine.ouvrir();
                 java.io.OutputStream sortie = new java.io.FileOutputStream(temporaire)) {
                byte[] bloc = new byte[65536];
                for (int n; (n = entree.read(bloc)) > 0; ) sortie.write(bloc, 0, n);
                ok = true;
            } catch (Exception e) {
                ok = false;
            }
            // vérifie que le fichier reçu est un PDF lisible
            if (ok) {
                try (android.os.ParcelFileDescriptor f = android.os.ParcelFileDescriptor.open(temporaire, android.os.ParcelFileDescriptor.MODE_READ_ONLY);
                     android.graphics.pdf.PdfRenderer pdf = new android.graphics.pdf.PdfRenderer(f)) {
                    ok = pdf.getPageCount() > 0;
                } catch (Exception e) {
                    ok = false;
                }
            }
            final boolean reussi = ok && temporaire.renameTo(fichierManuel(k));
            if (!reussi) temporaire.delete();
            runOnUiThread(() -> {
                if (isDestroyed()) return;
                attente.dismiss();
                if (reussi) { classe = k; voirManuel(k, 0); }
                else Toast.makeText(this, "Échec : vérifiez la connexion ou le fichier PDF", Toast.LENGTH_LONG).show();
            });
        }).start();
    }

    private void voirManuel(int k, int numero) {
        try (android.os.ParcelFileDescriptor f = android.os.ParcelFileDescriptor.open(fichierManuel(k), android.os.ParcelFileDescriptor.MODE_READ_ONLY);
             android.graphics.pdf.PdfRenderer pdf = new android.graphics.pdf.PdfRenderer(f)) {
            int total = pdf.getPageCount();
            int n = Math.max(0, Math.min(numero, total - 1));
            nouvellePage("Manuel " + Classes.NOMS[k] + " : " + (n + 1) + " / " + total);
            try (android.graphics.pdf.PdfRenderer.Page feuille = pdf.openPage(n)) {
                int largeur = getResources().getDisplayMetrics().widthPixels;
                android.graphics.Bitmap image = android.graphics.Bitmap.createBitmap(largeur,
                    largeur * feuille.getHeight() / feuille.getWidth(), android.graphics.Bitmap.Config.ARGB_8888);
                image.eraseColor(Color.WHITE);
                feuille.render(image, null, null, android.graphics.pdf.PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY);
                ImageView vue = new ImageView(this);
                vue.setImageBitmap(image);
                vue.setAdjustViewBounds(true);
                page.addView(vue, new LinearLayout.LayoutParams(-1, -2));
            }
            ViewGroupe l = ligne();
            bouton(l, "◀", VIOLET, v -> voirManuel(k, n - 1));
            bouton(l, "▶", VERT, v -> voirManuel(k, n + 1));
            bouton(colonne(), "🗑 Changer de manuel", 0xFFC62828, v -> { fichierManuel(k).delete(); themes(); });
            bouton(colonne(), "⬅ Retour", ORANGE, v -> themes());
        } catch (Exception e) {
            fichierManuel(k).delete();
            Toast.makeText(this, "Manuel illisible, ajoutez-le à nouveau", Toast.LENGTH_LONG).show();
            themes();
        }
    }

    private void lire(int n) {
        String lettre = n < 0 ? "" : String.valueOf(ALPHABET.charAt(n)).toUpperCase();
        String[] titres = {"Syllabes : ", "Mots : ", "Phrases : "};
        nouvellePage(partie == 5 ? "CI : leçon " + (n + 1) : partie == 1 ? "Tous les mots" : partie == 2 ? "Toutes les phrases" : partie == 0 ? titres[0] + lettre : Classes.NOMS[classe] + (partie == 3 ? " : mots" : partie == 6 ? " : écriture" : partie == 7 ? " : mon manuel" : partie == 8 ? " : lecture" : " : phrases"));
        Scene scene = new Scene();
        List<Video.Diapo> elements = contenu(n);
        barre = progression(elements.size(), 0);
        List<Runnable> lectures = new ArrayList<>();
        ViewGroupe commandes = ligne();
        bouton(commandes, "▶", VERT, v -> jouer(n, lectures, ++lecon, 0));
        bouton(commandes, "⏹", BLEU, v -> { lecon++; tts.stop(); });
        bouton(commandes, "🎬", 0xFFC62828, v -> enregistrer(n));
        for (Video.Diapo d : elements) {
            Runnable r = () -> { scene.montrer(d.grand, d.texte); dire(d.parle); };
            lectures.add(r);
            bouton(colonne(), d.texte, ORANGE, v -> { lecon++; r.run(); });
        }
        bouton(colonne(), "⬅ Retour", VIOLET, v -> { if (partie == 0) lettres(); else if (partie < 3) menu(); else if (partie == 5) leconsCI(); else themes(); });
        scene.montrer(elements.get(0).grand, elements.get(0).texte);
        int numero = ++lecon;
        page.postDelayed(() -> jouer(n, lectures, numero, 0), 800);
    }

    private void calculsCI() {
        nouvellePage("Calculs par classe");
        for (int i = 0; i < CalculsCI.LISTE.length; i++) {
            final int k = i;
            if (i == 0) texte("Classe de CI", 26, VIOLET);
            else if (i >= 20 && i % 5 == 0) texte(new String[]{"CP", "CE1", "CE2", "CM1", "CM2"}[(i - 20) / 5], 26, VIOLET);
            bouton(colonne(), (i + 1) + ". " + CalculsCI.LISTE[i].split(";")[0], VIOLET, v -> { score = 0; exercice(k); });
        }
        bouton(colonne(), "⬅ Menu", ORANGE, v -> menu());
    }

    private void exercice(int k) {
        nouvellePage(CalculsCI.LISTE[k].split(";")[0]);
        CalculsCI.Exercice e = CalculsCI.creer(k, hasard);
        texte("⭐ " + score, 24, VIOLET);
        sauter(texte(e.objets, 34, VIOLET));
        texte(e.texte, 40, VIOLET);
        TextView message = texte("", 26, VERT);
        ViewGroupe l = ligne();
        final boolean[] fini = {false};
        for (String x : e.choix) {
            bouton(l, x, ORANGE, v -> {
                if (fini[0]) return;
                if (!x.equals(e.reponse)) {
                    message.setText("🤔 Essaie encore");
                    dire("Essaie encore");
                    return;
                }
                fini[0] = true;
                score++;
                message.setText("🎉 " + e.correction);
                confettis();
                dire("Bravo ! " + e.correction);
                LinearLayout ici = page;
                ici.postDelayed(() -> { if (page == ici && !enMenu) exercice(k); }, 4000);
            });
        }
        bouton(colonne(), "🔊 Écouter", VERT, v -> dire(e.parle));
        bouton(colonne(), "🎬 Vidéo de la leçon", 0xFFC62828, v -> {
            List<Video.Diapo> d = new ArrayList<>();
            for (int i = 0; i < 6; i++) {
                CalculsCI.Exercice x = CalculsCI.creer(k, hasard);
                d.add(new Video.Diapo("🤔", x.texte, x.parle));
                d.add(new Video.Diapo("🎉", x.correction, x.correction));
            }
            exporter(d, "calcul_" + (k + 1));
        });
        bouton(colonne(), "⬅ Leçons", BLEU, v -> calculsCI());
        LinearLayout ici = page;
        ici.postDelayed(() -> { if (page == ici) dire(e.parle); }, 600);
    }

    private void enregistrer(int n) {
        String nom = partie == 5 ? "CI_lecon_" + (n + 1) : partie == 1 ? "tous_les_mots" : partie == 2 ? "toutes_les_phrases" : partie == 0 ? "syllabes_" + ALPHABET.charAt(n)
            : Classes.NOMS[classe] + (partie == 3 ? "_mots_" : partie == 6 ? "_ecriture_" : partie == 7 ? "_manuel_" : partie == 8 ? "_lecture_" : "_phrases_") + (n + 1);
        exporter(contenu(n), nom);
    }

    private void exporter(List<Video.Diapo> diapos, String nom) {
        if (android.os.Build.VERSION.SDK_INT < 29 || !voixPrete) {
            Toast.makeText(this, "Il faut Android 10 ou plus et la voix française", Toast.LENGTH_LONG).show();
            return;
        }
        lecon++;
        tts.stop();
        boolean fille = fille();
        android.app.AlertDialog attente = new android.app.AlertDialog.Builder(this)
            .setMessage("Création de la vidéo, patientez…").setCancelable(false).show();
        new Thread(() -> {
            String message;
            try {
                Video.creer(getApplicationContext(), tts, nom, diapos, fille);
                message = "Vidéo enregistrée dans Movies/repeti'k";
            } catch (Exception e) {
                message = "Échec : " + e.getMessage();
            }
            final String m = message;
            runOnUiThread(() -> {
                if (isDestroyed()) return;
                attente.dismiss();
                Toast.makeText(this, m, Toast.LENGTH_LONG).show();
            });
        }).start();
    }

    // lit les syllabes l'une après l'autre
    private void jouer(int n, List<Runnable> lectures, int numero, int i) {
        if (numero != lecon) return;
        if (i >= lectures.size()) {
            if (partie == 0) memoire.edit().putBoolean("l" + n, true).apply();
            confettis();
            dire("Bravo ! Tu as fini la leçon");
            return;
        }
        lectures.get(i).run();
        barre.setProgress(i + 1);
        suivant(n, lectures, numero, i + 1);
    }

    // attend la fin de la voix, puis laisse le temps de répéter
    private void suivant(int n, List<Runnable> lectures, int numero, int i) {
        page.postDelayed(() -> {
            if (numero != lecon) return;
            if (tts.isSpeaking()) suivant(n, lectures, numero, i);
            else page.postDelayed(() -> jouer(n, lectures, numero, i), 1500);
        }, 500);
    }

    @Override protected void onPause() {
        lecon++;
        if (tts != null) tts.stop();
        super.onPause();
    }

    private void calcul(boolean plus) {
        nouvellePage("⭐ " + score);
        int a = 1 + hasard.nextInt(plus ? 5 : 9);
        int b = 1 + hasard.nextInt(plus ? 5 : a);
        int resultat = plus ? a + b : a - b;
        String question = "Combien font " + a + (plus ? " plus " : " moins ") + b + " ?";
        texte(a + (plus ? " + " : " − ") + b + " = ?", 48, VIOLET);

        GridLayout grille = new GridLayout(this);
        grille.setColumnCount(5);
        page.addView(grille, new LinearLayout.LayoutParams(-2, -2));
        int total = plus ? a + b : a;
        for (int i = 0; i < total; i++) {
            TextView o = new TextView(this);
            o.setText(plus && i >= a ? "🍌" : "🍎");
            o.setTextSize(38);
            o.setPadding(8, 8, 8, 8);
            grille.addView(o);
            o.setAlpha(0);
            o.animate().alpha(1).setStartDelay(i * 250L).start();
            // soustraction : les pommes retirées s'effacent
            if (!plus && i >= resultat)
                o.postDelayed(() -> o.animate().alpha(0.15f).translationY(30).setStartDelay(0).setDuration(700).start(), total * 250L + 800);
        }

        TextView message = texte("", 30, VERT);
        List<Integer> choix = new ArrayList<>();
        choix.add(resultat);
        while (choix.size() < 3) {
            int x = hasard.nextInt(11);
            if (!choix.contains(x)) choix.add(x);
        }
        Collections.shuffle(choix);
        ViewGroupe l = ligne();
        final boolean[] fini = {false};
        for (int x : choix) {
            bouton(l, String.valueOf(x), ORANGE, v -> {
                if (fini[0]) return;
                if (x == resultat) {
                    fini[0] = true;
                    score++;
                    message.setText("🎉 Bravo !");
                    confettis();
                    sauter(message);
                    dire("Bravo ! La réponse est " + resultat);
                    LinearLayout ici = page;
                    ici.postDelayed(() -> { if (page == ici && !enMenu) calcul(plus); }, 2500);
                } else {
                    message.setText("🤔 Essaie encore");
                    v.animate().rotationBy(360).setDuration(500).start();
                    dire("Essaie encore");
                }
            });
        }
        bouton(colonne(), "🔊 Écouter", VIOLET, v -> dire(question));
        bouton(colonne(), "⬅ Menu", BLEU, v -> menu());
        page.postDelayed(() -> dire(question), 500);
    }

    @Override public void onBackPressed() {
        if (enMenu) super.onBackPressed(); else menu();
    }

    @Override protected void onDestroy() {
        tts.shutdown();
        super.onDestroy();
    }
}
