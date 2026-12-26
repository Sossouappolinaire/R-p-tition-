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
        "À manger|Sika mange du riz.|Koffi boit du lait.",
        "Le matin d'Ali|Ali se lève tôt.|Il lave sa tête et ses mains.|Maman lui donne du riz.|Papa lui donne son sac.|Ali va à l'école.|Il est content."
    }, { // CP
        "Au marché|Maman va au marché.|Elle achète du poisson.|Je porte le panier.",
        "À l'école|La cloche sonne.|Nous entrons en classe.|Le maître nous salue.",
        "Mon village|Le matin, papi va au champ.|Mamie puise de l'eau.",
        "Sous l'arbre|Il fait chaud.|Les enfants se reposent sous le grand arbre.",
        "La robe neuve|Afi a une robe neuve.|Elle remercie sa maman.",
        "Sur la route|Koffi regarde à gauche, puis à droite.|Il traverse avec son père.",
        "La journée d'Afi|Le coq chante et Afi se réveille.|Elle salue ses parents.|Elle balaie la cour avec sa mère.|Ensuite, elle prend son bain et s'habille.|À l'école, elle lit et elle écrit.|À midi, elle mange avec son frère.|Le soir, elle aide à ranger la maison.|Puis elle s'endort sous sa moustiquaire."
    }, { // CE1
        "L'homme et sa santé|Sika a mal au ventre.|Sa mère la conduit au centre de santé.|Depuis ce jour, elle lave toujours ses fruits.",
        "L'environnement naturel|Les ordures bouchent le caniveau.|Quand la pluie tombe, l'eau entre dans les maisons.|Les voisins nettoient le quartier ensemble.",
        "L'enfant et son environnement technique|La radio de grand-père ne parle plus.|Toni change les piles.|La musique revient et grand-père sourit.",
        "Les droits et devoirs de l'enfant|Chaque enfant a le droit d'aller à l'école.|Il a aussi le devoir de respecter les autres.",
        "La famille et le quartier|Dimanche, toute la famille se réunit.|Les voisins viennent saluer.|Baké sert de l'eau aux invités.",
        "Le patrimoine socio-culturel|Le soir, mamie raconte un conte.|Les tambours résonnent au loin.|Les enfants écoutent sans bruit.",
        "Les structures administratives|Papa va à la mairie.|Il demande l'acte de naissance de Bébé.|L'agent l'accueille poliment.",
        "Le jardin de l'école|Cette année, la classe de Koffi prépare un jardin.|Les élèves enlèvent les cailloux et retournent la terre.|Le maître leur montre comment semer les graines.|Chaque matin, un groupe apporte de l'eau.|Au bout d'une semaine, de petites feuilles vertes apparaissent.|Les enfants sont très fiers.|Ils ont compris qu'une plante a besoin d'eau, de soleil et de soins.|Bientôt, ils récolteront des tomates et des légumes."
    }, { // CE2
        "Voyage vers le nord|Le car quitte Cotonou à l'aube.|Peu à peu, les palmiers laissent place à la savane.|Le soir, Ama arrive à Natitingou.",
        "La moustiquaire|Koffi trouvait sa moustiquaire gênante.|Après une forte fièvre, il comprit qu'elle le protégeait du paludisme.",
        "Le portefeuille|Sur le chemin, Awa trouve un portefeuille.|Elle le remet au chef du quartier.|Son propriétaire la remercie avec émotion.",
        "La pirogue de Ganvié|Sèna passe ses vacances chez son oncle à Ganvié.|Dans ce village, les maisons sont construites sur l'eau.|Pour aller au marché, il faut prendre une pirogue.|Le premier jour, Sèna a un peu peur.|La pirogue bouge et l'eau lui semble profonde.|Son oncle lui apprend à rester assise au milieu.|Peu à peu, elle admire les oiseaux, les filets et les marchandes.|Le soir, le soleil colore le lac en orange.|Sèna voudrait déjà revenir l'année prochaine."
    }, { // CM1
        "Le voyage d'une goutte|Chauffée par le soleil, une goutte quitte la lagune.|Elle rejoint un nuage, voyage longtemps, puis retombe sur un champ de maïs.",
        "La coopérative|Autrefois, chaque paysan vendait seul sa récolte.|Depuis qu'ils se sont unis, ils obtiennent de meilleurs prix.",
        "La lettre|Mariam relit sa lettre avant de l'envoyer.|Elle découvre deux erreurs d'accord et les corrige avec soin.",
        "Le puits du village|Autrefois, les femmes du village marchaient très loin pour chercher de l'eau.|Les filles les accompagnaient et arrivaient souvent en retard à l'école.|Un jour, les habitants se réunirent sous le grand arbre.|Après une longue discussion, ils décidèrent de construire un puits.|Les uns apportèrent des pierres, les autres préparèrent les repas des ouvriers.|Au bout de plusieurs semaines, l'eau jaillit enfin.|Toute la population fit la fête.|Depuis, un comité veille à la propreté du puits.|Grâce à cet effort commun, les enfants arrivent à l'heure en classe."
    }, { // CM2
        "Le bois sacré|Les anciens protègent la forêt depuis des générations.|Quand des hommes voulurent y couper des arbres, tout le village s'y opposa.",
        "Au musée|Devant un trône ancien, Sèna imagine la cour des rois d'Abomey.|Elle comprend que le passé éclaire le présent.",
        "La rumeur|Un message annonçait la fermeture du marché.|Avant de le partager, Yao interrogea sa mère.|La nouvelle était fausse.",
        "Le choix de Yao|Yao aimait beaucoup son téléphone et passait ses soirées à regarder des vidéos.|Peu à peu, il oublia ses leçons et se coucha de plus en plus tard.|En classe, il avait du mal à suivre et ses notes baissèrent.|Son père ne le gronda pas, mais il prit le temps de parler avec lui.|Ensemble, ils établirent des heures pour le travail, le jeu et le repos.|Les premiers jours furent difficiles.|Yao découvrit pourtant qu'il retenait mieux ses leçons après une bonne nuit.|Il retrouva aussi le plaisir de jouer au ballon avec ses amis.|À la fin du trimestre, ses résultats s'étaient nettement améliorés."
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
