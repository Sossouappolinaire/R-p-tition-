package com.example.syllabes;

import android.graphics.*;

/** L'enfant dessiné et son tableau, sur une scène de 480 x 640. */
class Dessin {
    static void scene(Canvas c, String image, String texte, boolean bouche, boolean fille) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setTextAlign(Paint.Align.CENTER);
        p.setColor(Color.WHITE);
        c.drawRoundRect(10, 10, 470, 310, 30, 30, p);
        p.setTextSize(110);
        p.setColor(Color.BLACK);
        c.drawText(image, 240, 135, p);
        p.setColor(0xFF6A1BB1);
        p.setFakeBoldText(true);
        float taille = 58;
        java.util.List<String> lignes;
        while (true) {
            p.setTextSize(taille);
            lignes = new java.util.ArrayList<>();
            String ligne = "";
            for (String m : texte.split(" ")) {
                String essai = ligne.isEmpty() ? m : ligne + " " + m;
                if (p.measureText(essai) > 430 && !ligne.isEmpty()) { lignes.add(ligne); ligne = m; }
                else ligne = essai;
            }
            lignes.add(ligne);
            if (lignes.size() <= 2 || taille <= 30) break;
            taille -= 4;
        }
        for (int i = 0; i < lignes.size(); i++) c.drawText(lignes.get(i), 240, 210 + i * taille * 1.2f, p);

        // cheveux, corps, tête
        p.setColor(0xFF231712);
        if (fille) { c.drawCircle(140, 405, 40, p); c.drawCircle(340, 405, 40, p); }
        c.drawCircle(240, 425, 98, p);
        p.setColor(fille ? 0xFFD7B98E : 0xFF1565C0);
        c.drawRoundRect(140, 525, 340, 700, 60, 60, p);
        p.setColor(0xFF8D5524);
        c.drawCircle(240, 445, 90, p);
        p.setColor(Color.WHITE);
        c.drawCircle(207, 425, 17, p);
        c.drawCircle(273, 425, 17, p);
        boolean cligne = System.currentTimeMillis() % 3000 < 150;
        p.setColor(cligne ? 0xFF8D5524 : Color.BLACK);
        c.drawCircle(209, 427, 9, p);
        c.drawCircle(271, 427, 9, p);
        p.setColor(0xFF5A1010);
        if (bouche) c.drawOval(215, 470, 265, 515, p);
        else c.drawArc(205, 450, 275, 500, 20, 140, false, p);
        p.setTextSize(70);
        c.drawText("👉", 90, 380, p);
    }
}
