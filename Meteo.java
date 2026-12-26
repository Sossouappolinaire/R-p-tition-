package com.example.syllabes;

import org.json.*;

/** Météo au chef-lieu de chaque département, données Open-Meteo.com. */
class Meteo {
    // département, chef-lieu, latitude, longitude
    static final String[][] LIEUX = {
        {"Alibori", "Kandi", "11.13", "2.94"}, {"Atacora", "Natitingou", "10.30", "1.38"},
        {"Atlantique", "Allada", "6.67", "2.15"}, {"Borgou", "Parakou", "9.34", "2.63"},
        {"Collines", "Dassa-Zoumè", "7.75", "2.18"}, {"Couffo", "Aplahoué", "6.93", "1.68"},
        {"Donga", "Djougou", "9.71", "1.67"}, {"Littoral", "Cotonou", "6.37", "2.39"},
        {"Mono", "Lokossa", "6.64", "1.72"}, {"Ouémé", "Porto-Novo", "6.50", "2.60"},
        {"Plateau", "Pobè", "6.98", "2.67"}, {"Zou", "Abomey", "7.18", "1.99"}
    };

    // communes de chaque département, même ordre que LIEUX
    static final String[] COMMUNES = {
        "Banikoara,Gogounou,Kandi,Karimama,Malanville,Ségbana",
        "Boukoumbé,Cobly,Kérou,Kouandé,Matéri,Natitingou,Péhunco,Tanguiéta,Toucountouna",
        "Abomey-Calavi,Allada,Kpomassè,Ouidah,Sô-Ava,Toffo,Tori-Bossito,Zè",
        "Bembéréké,Kalalé,N'Dali,Nikki,Parakou,Pèrèrè,Sinendé,Tchaourou",
        "Bantè,Dassa-Zoumè,Glazoué,Ouèssè,Savalou,Savè",
        "Aplahoué,Djakotomey,Dogbo,Klouékanmè,Lalo,Toviklin",
        "Bassila,Copargo,Djougou,Ouaké",
        "Cotonou",
        "Athiémé,Bopa,Comè,Grand-Popo,Houéyogbé,Lokossa",
        "Adjarra,Adjohoun,Aguégués,Akpro-Missérété,Avrankou,Bonou,Dangbo,Porto-Novo,Sèmè-Kpodji",
        "Adja-Ouèrè,Ifangni,Kétou,Pobè,Sakété",
        "Abomey,Agbangnizoun,Bohicon,Covè,Djidja,Ouinhi,Za-Kpota,Zagnanado,Zogbodomey"
    };

    // cherche la latitude et la longitude d'une commune du Bénin
    static String[] situer(String ville) throws Exception {
        java.net.HttpURLConnection c = (java.net.HttpURLConnection) new java.net.URL(
            "https://geocoding-api.open-meteo.com/v1/search?count=1&language=fr&countryCode=BJ&name="
            + java.net.URLEncoder.encode(ville, "UTF-8")).openConnection();
        c.setConnectTimeout(10000);
        c.setReadTimeout(10000);
        try (java.util.Scanner s = new java.util.Scanner(c.getInputStream(), "UTF-8")) {
            JSONObject lieu = new JSONObject(s.useDelimiter("\\A").next())
                .getJSONArray("results").getJSONObject(0);
            return new String[]{lieu.getString("latitude"), lieu.getString("longitude")};
        } finally {
            c.disconnect();
        }
    }

    // image et mots pour chaque code météo international (WMO)
    static String[] ciel(int code) {
        if (code == 0) return new String[]{"☀️", "du soleil"};
        if (code <= 2) return new String[]{"🌤️", "du soleil et quelques nuages"};
        if (code == 3) return new String[]{"☁️", "un ciel couvert"};
        if (code == 45 || code == 48) return new String[]{"🌫️", "du brouillard"};
        if (code >= 95) return new String[]{"⛈️", "un orage"};
        return new String[]{"🌧️", "de la pluie"};
    }

    // renvoie {texte affiché, texte prononcé}
    static String[] charger(String ville, String latitude, String longitude) throws Exception {
        java.net.HttpURLConnection c = (java.net.HttpURLConnection) new java.net.URL(
            "https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + longitude
            + "&current=temperature_2m,weather_code"
            + "&daily=weather_code,temperature_2m_max,temperature_2m_min,precipitation_probability_max"
            + "&hourly=temperature_2m,weather_code,precipitation_probability&forecast_hours=24"
            + "&timezone=auto&forecast_days=3").openConnection();
        c.setConnectTimeout(10000);
        c.setReadTimeout(10000);
        JSONObject r;
        try (java.util.Scanner s = new java.util.Scanner(c.getInputStream(), "UTF-8")) {
            r = new JSONObject(s.useDelimiter("\\A").next());
        } finally {
            c.disconnect();
        }
        JSONObject a = r.getJSONObject("current"), j = r.getJSONObject("daily");
        long t = Math.round(a.getDouble("temperature_2m"));
        String[] maintenant = ciel(a.getInt("weather_code"));
        StringBuilder ecran = new StringBuilder(maintenant[0] + "  " + t + " °C\n" + maintenant[1] + "\n");
        String[] jours = {"Aujourd'hui", "Demain", "Après-demain"};
        for (int i = 0; i < 3; i++) {
            ecran.append("\n").append(jours[i]).append(" : ")
                .append(ciel(j.getJSONArray("weather_code").getInt(i))[0]).append(" ")
                .append(Math.round(j.getJSONArray("temperature_2m_min").getDouble(i))).append(" à ")
                .append(Math.round(j.getJSONArray("temperature_2m_max").getDouble(i))).append(" °C, pluie ")
                .append(j.getJSONArray("precipitation_probability_max").optInt(i)).append(" %");
        }
        JSONObject h = r.getJSONObject("hourly");
        JSONArray heures = h.getJSONArray("time");
        ecran.append("\n\nHeure par heure");
        for (int i = 0; i < heures.length(); i++) {
            ecran.append("\n").append(heures.getString(i).substring(11, 16)).append("  ")
                .append(ciel(h.getJSONArray("weather_code").getInt(i))[0]).append("  ")
                .append(Math.round(h.getJSONArray("temperature_2m").getDouble(i))).append(" °C  💧")
                .append(h.getJSONArray("precipitation_probability").optInt(i)).append(" %");
        }
        String voix = "À " + ville + ", il fait " + t + " degrés, avec " + maintenant[1]
            + ". Aujourd'hui, le risque de pluie est de "
            + j.getJSONArray("precipitation_probability_max").optInt(0) + " pour cent.";
        return new String[]{ecran.toString(), voix};
    }
}
