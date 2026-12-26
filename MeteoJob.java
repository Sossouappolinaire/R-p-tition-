package com.example.syllabes;

import android.app.*;
import android.app.job.*;
import android.content.*;
import android.os.Build;

/** Notification météo, actualisée environ toutes les heures pour la ville choisie. */
public class MeteoJob extends JobService {
    static final int ID = 42;

    static SharedPreferences memoire(Context c) {
        return c.getSharedPreferences("progres", MODE_PRIVATE);
    }

    static boolean active(Context c) { return memoire(c).contains("notifNom"); }

    static void activer(Context c, String nom, String latitude, String longitude) {
        memoire(c).edit().putString("notifNom", nom).putString("notifLat", latitude)
            .putString("notifLon", longitude).apply();
        c.getSystemService(JobScheduler.class).schedule(
            new JobInfo.Builder(ID, new ComponentName(c, MeteoJob.class))
                .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY)
                .setPeriodic(60 * 60 * 1000L)
                .setPersisted(true)
                .build());
    }

    static void arreter(Context c) {
        memoire(c).edit().remove("notifNom").apply();
        c.getSystemService(JobScheduler.class).cancel(ID);
        c.getSystemService(NotificationManager.class).cancel(ID);
    }

    static void montrer(Context c, String nom, String[] meteo) {
        NotificationManager gestion = c.getSystemService(NotificationManager.class);
        Notification.Builder n;
        if (Build.VERSION.SDK_INT >= 26) {
            gestion.createNotificationChannel(new NotificationChannel("meteo", "Météo", NotificationManager.IMPORTANCE_LOW));
            n = new Notification.Builder(c, "meteo");
        } else {
            n = new Notification.Builder(c);
        }
        String[] lignes = meteo[0].split("\n");
        n.setSmallIcon(android.R.drawable.ic_menu_day)
            .setContentTitle(nom + " : " + lignes[0])
            .setContentText(lignes[1])
            .setStyle(new Notification.BigTextStyle().bigText(meteo[1]))
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setShowWhen(true)
            .setContentIntent(PendingIntent.getActivity(c, 0, new Intent(c, MainActivity.class),
                PendingIntent.FLAG_IMMUTABLE));
        gestion.notify(ID, n.build());
    }

    @Override public boolean onStartJob(JobParameters travail) {
        SharedPreferences m = memoire(this);
        String nom = m.getString("notifNom", null);
        if (nom == null) return false;
        new Thread(() -> {
            try {
                String[] meteo = Meteo.charger(nom, m.getString("notifLat", ""), m.getString("notifLon", ""));
                if (active(this)) montrer(this, nom, meteo);
            } catch (Exception e) {
                android.util.Log.w("meteo", e);
            }
            jobFinished(travail, false);
        }).start();
        return true;
    }

    @Override public boolean onStopJob(JobParameters travail) { return true; }
}
