package com.example.syllabes;

/** Textes de lecture originaux (ils ne viennent pas des manuels) et liens INFRE. */
class Lectures {
    // titre|phrase|phrase... ; le CE1 suit les chapitres relevés dans « Je lis tout seul »
    static final String[][] TEXTES = {{ // CI
        "La famille|Voici papa.|Voici maman.|Bébé rit.",
        "Le corps|Ali a deux mains.|Il lave sa tête.",
        "La classe|Awa a un sac.|Elle a une ardoise.",
        "La maison|La lampe est là.|La natte est là.",
        "Les animaux|Le coq chante.|Le chat dort.",
        "À manger|Sika mange du riz.|Koffi boit du lait."
    }, { // CP
        "Au marché|Maman va au marché.|Elle achète du poisson.|Je porte le panier.",
        "À l'école|La cloche sonne.|Nous entrons en classe.|Le maître nous salue.",
        "Mon village|Le matin, papi va au champ.|Mamie puise de l'eau.",
        "Sous l'arbre|Il fait chaud.|Les enfants se reposent sous le grand arbre.",
        "La robe neuve|Afi a une robe neuve.|Elle remercie sa maman.",
        "Sur la route|Koffi regarde à gauche, puis à droite.|Il traverse avec son père."
    }, { // CE1
        "L'homme et sa santé|Sika a mal au ventre.|Sa mère la conduit au centre de santé.|Depuis ce jour, elle lave toujours ses fruits.",
        "L'environnement naturel|Les ordures bouchent le caniveau.|Quand la pluie tombe, l'eau entre dans les maisons.|Les voisins nettoient le quartier ensemble.",
        "L'enfant et son environnement technique|La radio de grand-père ne parle plus.|Toni change les piles.|La musique revient et grand-père sourit.",
        "Les droits et devoirs de l'enfant|Chaque enfant a le droit d'aller à l'école.|Il a aussi le devoir de respecter les autres.",
        "La famille et le quartier|Dimanche, toute la famille se réunit.|Les voisins viennent saluer.|Baké sert de l'eau aux invités.",
        "Le patrimoine socio-culturel|Le soir, mamie raconte un conte.|Les tambours résonnent au loin.|Les enfants écoutent sans bruit.",
        "Les structures administratives|Papa va à la mairie.|Il demande l'acte de naissance de Bébé.|L'agent l'accueille poliment."
    }, { // CE2
        "Voyage vers le nord|Le car quitte Cotonou à l'aube.|Peu à peu, les palmiers laissent place à la savane.|Le soir, Ama arrive à Natitingou.",
        "La moustiquaire|Koffi trouvait sa moustiquaire gênante.|Après une forte fièvre, il comprit qu'elle le protégeait du paludisme.",
        "Le portefeuille|Sur le chemin, Awa trouve un portefeuille.|Elle le remet au chef du quartier.|Son propriétaire la remercie avec émotion."
    }, { // CM1
        "Le voyage d'une goutte|Chauffée par le soleil, une goutte quitte la lagune.|Elle rejoint un nuage, voyage longtemps, puis retombe sur un champ de maïs.",
        "La coopérative|Autrefois, chaque paysan vendait seul sa récolte.|Depuis qu'ils se sont unis, ils obtiennent de meilleurs prix.",
        "La lettre|Mariam relit sa lettre avant de l'envoyer.|Elle découvre deux erreurs d'accord et les corrige avec soin."
    }, { // CM2
        "Le bois sacré|Les anciens protègent la forêt depuis des générations.|Quand des hommes voulurent y couper des arbres, tout le village s'y opposa.",
        "Au musée|Devant un trône ancien, Sèna imagine la cour des rois d'Abomey.|Elle comprend que le passé éclaire le présent.",
        "La rumeur|Un message annonçait la fermeture du marché.|Avant de le partager, Yao interrogea sa mère.|La nouvelle était fausse."
    }};

    private static final String BASE = "https://www.infre-benin.org/repertoire-download.html";
    // même ordre que Classes.NOMS ; pas de manuel de lecture CE2 ni CM1 trouvé dans le répertoire
    static final String[] MANUELS = {
        BASE + "?file=files/INFRE/biblio/DECODABLE%20CI_EDITION%202021_11%2004%202024.pdf",
        BASE + "?file=files/INFRE/biblio/De%CC%81codable%20CP_Version%20du%2027%2009%2022.pdf",
        BASE + "?file=files/INFRE/biblio/Manuel%20Franc%CC%A7ais%20CE1%202008.pdf",
        BASE,
        BASE,
        BASE + "?file=files/INFRE/biblio/Manuel%20Fran%C3%A7ais%20CM2.%202004.pdf"
    };
}
