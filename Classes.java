package com.example.syllabes;

/** Lecture par classe. Listes originales, à comparer avec les manuels. */
class Classes {
    static final String[] NOMS = {"CI", "CP", "CE1", "CE2", "CM1", "CM2"};
    // thème:image:mots
    static final String[][] MOTS = {{
        "La famille:👪:pa-pa ma-man bé-bé ta-ta pa-pi ma-mie fils fil-le frè-re sœur on-cle a-mi",
        "Le corps:🧍:tê-te bras main pied nez œil bou-che dos dent jou cou doigt",
        "La classe:🏫:sac ca-hier li-vre sty-lo craie ta-ble banc rè-gle gom-me ar-doi-se mur por-te",
        "La maison:🏠:lit bol pot nat-te lam-pe clé seau ba-lai tas-se sa-von ra-dio chai-se",
        "Les animaux:🐐:chat chien coq pou-le bi-que mou-ton bœuf ca-nard rat â-ne pin-ta-de lé-zard",
        "À manger:🍲:riz pain lait œuf i-gna-me ma-nioc maïs ha-ri-cot man-gue ba-na-ne to-ma-te sel"
    }, {
        "Le marché:🧺:mar-ché pa-nier ven-deu-se mon-naie pois-son vian-de oi-gnon pi-ment a-na-nas o-ran-ge pa-pa-ye ar-gent",
        "L'école:✏️:maî-tre maî-tres-se é-lè-ve ta-bleau leçon de-voir cray-on tail-le-cray-on cour drapeau ré-cré-a-tion di-rec-teur",
        "Le village:🛖:vil-la-ge ca-se puits champ ri-viè-re pi-ro-gue fi-let pê-cheur chas-seur for-ge-ron po-tier tis-se-rand",
        "La nature:🌳:ar-bre feuil-le fleur ra-ci-ne pluie so-leil é-toi-le nua-ge ter-re vent her-be sa-ble",
        "Les vêtements:👕:che-mi-se pan-ta-lon ro-be pa-gne bou-bou cha-peau fou-lard chaus-su-re san-da-le cein-tu-re po-che bou-ton",
        "La route:🚲:rou-te vé-lo mo-to voi-tu-re ca-mion train ba-teau a-vion pont trot-toir car-re-four feu"
    }, {
        "La santé:🏥:san-té hô-pi-tal mé-de-cin in-fir-miè-re mé-di-ca-ment vac-cin fiè-vre pro-pre-té mous-ti-quai-re blès-su-re pan-se-ment re-pos",
        "Les métiers:🧰:me-nui-sier ma-çon cou-tu-riè-re coif-feur mé-ca-ni-cien cul-ti-va-teur bou-lan-ger en-sei-gnant po-li-cier chauf-feur élec-tri-cien pein-tre",
        "Le temps:📅:lun-di mar-di mer-cre-di jeu-di ven-dre-di sa-me-di di-man-che ma-tin mi-di soir se-mai-ne an-née",
        "Le Bénin:🇧🇯:Bé-nin Co-to-nou Por-to-No-vo Pa-ra-kou A-bo-mey Oui-dah Na-ti-tin-gou Gan-vié pal-mier co-ton la-gu-ne sa-va-ne",
        "Les animaux sauvages:🦁:lion é-lé-phant sin-ge gi-ra-fe buf-fle pan-thè-re hy-è-ne cro-co-di-le hip-po-po-ta-me an-ti-lo-pe ser-pent per-ro-quet",
        "Les jeux:⚽:bal-lon cour-se saut cor-de bil-le tou-pie tam-bour dan-se chan-son é-qui-pe ga-gnant ar-bi-tre"
    },
    {
        "La géographie:🌍:con-ti-nent o-cé-an fron-tiè-re ca-pi-ta-le dé-par-te-ment com-mu-ne cli-mat sai-son har-mat-tan lit-to-ral",
        "La santé:🩺:pa-lu-dis-me vac-ci-na-tion hy-giè-ne nu-tri-tion res-pi-ra-tion di-ges-tion mi-cro-be é-pi-dé-mie gué-ri-son",
        "La société:🤝:ci-toy-en so-li-da-ri-té res-pect de-voir droit é-lec-tion mai-rie li-ber-té jus-ti-ce paix"
    }, {
        "Les sciences:🔬:ex-pé-rien-ce ob-ser-va-tion é-va-po-ra-tion con-den-sa-tion é-ner-gie é-lec-tri-ci-té tem-pé-ra-tu-re",
        "L'agriculture:🚜:ré-col-te se-mail-les ir-ri-ga-tion é-le-va-ge en-grais plan-ta-tion gre-nier co-o-pé-ra-ti-ve",
        "La grammaire:📝:ver-be su-jet com-plé-ment ad-jec-tif dé-ter-mi-nant pro-nom con-ju-gai-son ponc-tu-a-tion"
    }, {
        "L'environnement:♻️:en-vi-ron-ne-ment pol-lu-tion dé-fo-res-ta-tion re-boi-se-ment bi-o-di-ver-si-té é-ro-sion",
        "L'histoire:🏛️:ro-yau-me an-cêtre pa-tri-moi-ne in-dé-pen-dan-ce ré-pu-bli-que mo-nu-ment tra-di-tion",
        "La technologie:💻:or-di-na-teur in-ter-net cla-vier é-cran té-lé-com-mu-ni-ca-tion in-ven-tion sa-tel-li-te"
    }};
    // pages de 8 phrases
    static final String[][] PHRASES = {{
        "Papa lit.|Maman rit.|Bébé dort.|Ali a un sac.|Awa a une natte.|Le chat boit.|Le coq chante.|Je me lave.",
        "Voici mon ami.|La porte est ouverte.|Il mange du riz.|Elle porte un seau.|Le chien court.|J'ai deux mains.|La lampe brille.|Je dis bonjour.",
        "Sika balaie.|Kofi joue.|Le lait est blanc.|La mangue est mûre.|Papi est assis.|Je lève le doigt.|Il ferme le livre.|Merci maman."
    }, {
        "Maman va au marché avec son panier.|La vendeuse compte la monnaie.|Le maître écrit la leçon au tableau.|Les élèves jouent dans la cour.|Le pêcheur lance son filet.|La pirogue glisse sur la rivière.|La pluie arrose le champ.|Le vent secoue les feuilles.",
        "Awa met une jolie robe bleue.|Mon père répare son vélo.|Nous saluons le drapeau le matin.|Le potier fabrique une jarre.|Je regarde à gauche et à droite.|Ma sœur puise de l'eau au puits.|Le soleil chauffe le sable.|Je range mes cahiers dans mon sac.",
        "Le tisserand prépare un beau pagne.|Tata vend des oranges sucrées.|Le camion traverse le pont.|La directrice entre dans la classe.|Nous plantons un arbre à l'école.|Grand-père raconte un conte le soir.|Les moutons broutent l'herbe verte.|Je fais mes devoirs avant de jouer."
    }, {
        "Pour rester propre, je lave mes mains avant de manger.|La nuit, je dors sous une moustiquaire.|L'infirmière soigne la blessure de Koffi.|Le menuisier fabrique des tables pour notre école.|Dimanche, toute la famille se repose à la maison.|Cotonou est une grande ville au bord de la mer.|Porto-Novo est la capitale du Bénin.|À Ganvié, les maisons sont construites sur l'eau.",
        "Le cultivateur se lève tôt pour aller au champ.|Dans la savane, l'éléphant cherche de l'eau.|Le singe grimpe rapidement en haut de l'arbre.|Nos joueurs sont contents, car ils ont gagné la course.|La couturière coud une chemise avec beaucoup de soin.|Quand le feu est rouge, les voitures s'arrêtent.|Chaque matin, mon frère se brosse les dents.|Le coton pousse dans les champs du nord.",
        "Lorsque la cloche sonne, les élèves se mettent en rang.|Ma grand-mère prépare une sauce qui sent très bon.|Il faut boire de l'eau potable pour éviter les maladies.|Les enfants chantent et dansent au son du tambour.|Le boulanger pétrit la pâte pendant la nuit.|Nous devons protéger les arbres et les animaux.|Avant de traverser, je regarde bien la route.|Le perroquet répète tout ce qu'il entend."
    },
    {
        "Pendant l'harmattan, le vent sec apporte beaucoup de poussière.|Chaque citoyen a des droits, mais aussi des devoirs envers son pays.|Pour éviter le paludisme, nous dormons sous une moustiquaire imprégnée.|La solidarité consiste à aider ceux qui sont dans le besoin.|Après les pluies, les cultivateurs observent leurs champs avec espoir.|Le maire travaille avec le conseil communal pour le bien de tous.|Une bonne hygiène protège les enfants contre de nombreuses maladies.|Au bord du littoral, les pêcheurs réparent patiemment leurs filets."
    }, {
        "Sous l'effet de la chaleur, l'eau des marigots s'évapore lentement.|La coopérative aide les paysans à vendre leurs récoltes à un meilleur prix.|Avant de conclure, le savant observe et recommence son expérience.|Si nous économisons l'électricité, nos parents dépenseront moins d'argent.|Dans une phrase, le verbe s'accorde généralement avec son sujet.|Grâce à l'irrigation, certains jardins restent verts en saison sèche.|La vapeur se transforme en gouttelettes au contact d'une surface froide.|Les élèves qui lisent régulièrement enrichissent peu à peu leur vocabulaire."
    }, {
        "La déforestation menace de nombreux animaux qui perdent leur abri.|Le premier août, le Bénin célèbre l'anniversaire de son indépendance.|Protéger notre patrimoine, c'est transmettre notre histoire aux générations futures.|Bien qu'internet soit utile, il faut vérifier les informations qu'on y trouve.|Les jeunes arbres que nous avons plantés freineront l'érosion du sol.|Les anciens royaumes ont laissé des palais, des récits et des traditions.|Si chacun ramassait ses déchets, nos quartiers seraient plus agréables.|La persévérance permet souvent de réussir ce qui semblait impossible."
    }};
}
