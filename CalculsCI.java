package com.example.syllabes;

import java.util.*;

/** Calculs du CI, dans l'ordre de la progression du guide INFRE Bénin. */
class CalculsCI {
    // titre;type;min;max   C compter, K comparer, A ajouter, M nombre manquant, H moitié, R à rebours
    static final String[] LISTE = {
        "Les nombres 1 à 3;C;1;3", "Les nombres 3 à 5;C;3;5", "Le zéro;C;0;5", "Comparer de 0 à 5;K;0;5",
        "Ajouter jusqu'à 3;A;0;3", "Ajouter jusqu'à 5;A;0;5", "Nombre manquant jusqu'à 5;M;0;5",
        "Les nombres 5 à 7;C;5;7", "Les nombres 7 à 9;C;7;9", "Comparer de 5 à 9;K;5;9",
        "Ajouter jusqu'à 9;A;0;9", "Partager en deux;H;1;5", "Le nombre 10;C;8;10",
        "Ajouter jusqu'à 10;A;0;10", "Nombre manquant jusqu'à 10;M;0;10", "Les nombres 10 à 15;C;10;15",
        "Ajouter jusqu'à 15;A;0;15", "Les nombres 16 à 20;C;16;20", "Compter à rebours;R;1;20",
        "Nombre manquant jusqu'à 20;M;0;20",
        "Additions jusqu'à 100;P;1;50", "Soustractions jusqu'à 100;S;1;99", "Table de 2 à 5;X;2;5", "Additions de dizaines;P;10;60", "Petites soustractions;S;1;30",
        "Additions jusqu'à 1000;P;100;500", "Soustractions jusqu'à 1000;S;100;999", "Tables de multiplication;X;2;10", "Divisions simples;D;2;5", "Partages;D;2;10",
        "Grandes additions;P;1000;5000", "Grandes soustractions;S;1000;9999", "Multiplier un grand nombre;X;12;99", "Divisions;D;6;12", "Fractions simples;F;2;4",
        "Additions de milliers;P;10000;90000", "Multiplications;X;25;250", "Divisions à diviseur 2 chiffres;D;11;25", "Fractions d'un nombre;F;2;10", "Nombres décimaux;V;1;20",
        "Grands nombres;P;100000;900000", "Grandes différences;S;100000;999999", "Grandes multiplications;X;100;999", "Grandes divisions;D;25;99", "Décimaux avancés;V;10;200"
    };

    static class Exercice {
        String objets = "", texte, parle, correction, reponse;
        List<String> choix = new ArrayList<>();
    }

    static String objets(int n, String o) {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < n; i++) s.append(o).append(i % 5 == 4 ? "\n" : " ");
        return s.toString().trim();
    }

    private static String ecrire(int v, boolean decimal) {
        return decimal ? (v / 10) + "," + (v % 10) : String.valueOf(v);
    }

    private static Exercice operation(String type, int min, int max, Random h) {
        boolean dec = type.equals("V");
        int f = dec ? 10 : 1;
        int a = min * f + h.nextInt((max - min) * f + 1), b = min * f + h.nextInt((max - min) * f + 1);
        String signe = " + ", mot = " plus ";
        int bonne = a + b;
        if (type.equals("S")) {
            if (b > a) { int x = a; a = b; b = x; }
            bonne = a - b; signe = " − "; mot = " moins ";
        } else if (type.equals("X")) {
            b = 2 + h.nextInt(9);
            bonne = a * b; signe = " × "; mot = " fois ";
        } else if (type.equals("D")) {
            b = a; bonne = 2 + h.nextInt(11); a = b * bonne; signe = " ÷ "; mot = " divisé par ";
        }
        Exercice e = new Exercice();
        String question = ecrire(a, dec) + signe + ecrire(b, dec), dite = ecrire(a, dec) + mot + ecrire(b, dec);
        if (type.equals("F")) {
            int d = a;
            bonne = 2 + h.nextInt(11);
            question = "1/" + d + " de " + d * bonne;
            dite = "La fraction un sur " + d + " de " + d * bonne;
        }
        e.texte = question + " = ?";
        e.parle = "Combien font : " + dite + " ?";
        e.correction = question + " = " + ecrire(bonne, dec);
        e.reponse = ecrire(bonne, dec);
        e.choix.add(e.reponse);
        e.choix.add(ecrire(bonne + 1, dec));
        e.choix.add(ecrire(bonne + 10, dec));
        Collections.shuffle(e.choix, h);
        return e;
    }

    static Exercice creer(int lecon, Random h) {
        String[] t = LISTE[lecon].split(";");
        int min = Integer.parseInt(t[2]), max = Integer.parseInt(t[3]);
        int n = min + h.nextInt(max - min + 1), a = h.nextInt(n + 1), bonne = n;
        if ("PSXDVF".contains(t[1])) return operation(t[1], min, max, h);
        Exercice e = new Exercice();
        switch (t[1]) {
            case "C":
                e.objets = n == 0 ? "🧺" : objets(n, "🥭");
                e.texte = "Combien de mangues ?";
                e.parle = "Combien y a-t-il de mangues ?";
                e.correction = "Il y en a " + n;
                break;
            case "K":
                int b = min + h.nextInt(max - min + 1);
                e.texte = n + "  ?  " + b;
                e.parle = "Compare " + n + " et " + b;
                e.reponse = n < b ? "<" : n > b ? ">" : "=";
                e.correction = n + (n < b ? " est plus petit que " : n > b ? " est plus grand que " : " est égal à ") + b;
                Collections.addAll(e.choix, "<", "=", ">");
                return e;
            case "A":
                bonne = n;
                e.objets = objets(a, "🍎") + "\n➕\n" + objets(n - a, "🍌");
                e.texte = a + " + " + (n - a) + " = ?";
                e.parle = "Combien font " + a + " plus " + (n - a) + " ?";
                e.correction = a + " plus " + (n - a) + " égale " + n;
                break;
            case "M":
                bonne = n - a;
                e.texte = a + " + ? = " + n;
                e.parle = a + " plus combien égale " + n + " ?";
                e.correction = a + " plus " + bonne + " égale " + n;
                break;
            case "H":
                e.objets = objets(2 * n, "🍊");
                e.texte = "La moitié de " + 2 * n + " ?";
                e.parle = "Partage " + 2 * n + " oranges en deux parts égales. Combien dans chaque part ?";
                e.correction = "Chaque part a " + n + (n == 1 ? " orange" : " oranges");
                break;
            default:
                bonne = n - 1;
                e.texte = n + " , ?";
                e.parle = "On compte à rebours. Quel nombre vient après " + n + " ?";
                e.correction = "Après " + n + " vient " + bonne;
        }
        e.reponse = String.valueOf(bonne);
        e.choix.add(e.reponse);
        while (e.choix.size() < 3) {
            String x = String.valueOf(h.nextInt(Math.max(max, 3) + 1));
            if (!e.choix.contains(x)) e.choix.add(x);
        }
        Collections.shuffle(e.choix, h);
        return e;
    }
}
