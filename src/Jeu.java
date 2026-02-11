import extensions.File;
import extensions.CSVFile;
class Jeu extends Program{

    Pions newPion(TypePions pion,Couleur couleur){
        Pions p= new Pions();
        p.caracteristique = pion;
        p.couleur = couleur;
        return p;
    }

    Joueur newJoueur(String nom,Couleur couleur){
        Joueur j = new Joueur();
        j.nom = nom;
        j.couleur = couleur;
        return j;
    }

    Question newQuestion(String qst,String prop1,String prop2,String prop3,String rep){
        Question q = new Question();
        q.qst = qst;
        q.prop1 = prop1;
        q.prop2 = prop2;
        q.prop3 = prop3;
        q.rep = rep;
        return q;
    }

    void presentation(){
        println();
        println("Bonjour a vous et bienvenue dans notre jeu 'Le jeu de la Dame' ! Voici les règles :");
        println();
        println();
        println("2 equipes s'affrontent sur un plateau, les pions BLANCS et les pions NOIR.");
        println("Le but est très simple : avancer sur le plateau et éliminer tous vos adversaires jusqu'à ce qu'il ne reste plus aucun pion adverse en jeu.");
        println("Le pion peut avancer d'une case soit en ligne droite, soit en diagonale, selon la direction choisie. À toi de bien choisir ta trajectoire pour avancer et surprendre tes adversaires !");
        println("Pour faire avancer ton pion, commence par entrer la lettre (en majuscule) de sa position, puis le chiffre qui lui correspond !");
        println();
        println("Seulement avancer ne sera pas aussi facile que vous le pensez :)");
        println();
        println("À chaque tour, tu devras répondre à une question. Tu auras trois réponses possibles, mais une seule est correcte !");
        println();
        println("Si tu choisis la bonne réponse alors tu pourras avancer.");
        println("Si tu choisis la mauvaise réponse, pas de chance ! Tu resteras sur ta case pour ce tour.");
        println("Plus tu avances, plus les questions deviennent difficiles. Prépare-toi à réfléchir davantage à chaque étape !");
        println();
        println("Si ton pion atteint la dernière case de l'autre côté du plateau, bravo ! Il se transforme en reine, la pièce la plus forte du jeu. Avec une reine, tu pourras être encore plus puissant pour éliminer les autres pions !");
        println("Mais attention tu n'auras le droit qu'a une seule donc fait bien attention a elle !");
        println();
        println("Bravo, tu sais maintenant tout ce qu'il faut pour jouer ! Amuse-toi bien, et surtout, n'oublie pas d'apprendre en t'amusant !");
        println();
        println();
        println("Appuie sur Entrée pour continuer vers le jeu...");
    }

    void bienvenue(){
        println("Bienvenue dans notre jeu !");
        println();
        println();
        println();
        println("Appuie sur Entrée pour commencer...");
        String entree;
        do {
            entree = readString();
            if(!equals(entree,"")){
                println("Appuie simplement sur Entrée pour continuer, pas besoin de taper autre chose !");
            }
        }while(!equals(entree,""));
        println();
        println("Super ! C'est parti !");
    }

    void continuer(){
        String entree;
        do{
            entree = readString();
            if(!equals(entree,"")){
                println("Appuie simplement sur Entrée pour continuer, pas besoin de taper autre chose !");
            }
        }while(!equals(entree,""));
        espace();
        println("Bon jeu !");
    }

    void afficherAnim(String nomFichier){
        File f = newFile(nomFichier);
        while(ready(f)){
            println(readLine(f));
        }
    }

    Pions determineCase(int idxLigne, int idxColonne){
        if((idxLigne+idxColonne) % 2 ==0){
            return newPion(TypePions.Vide,Couleur.BLANC);
        }
        return newPion(TypePions.Vide, Couleur.NOIR);
    }
    
    void test_determineCase(){
        Pions case00 = determineCase(0,0);
        assertTrue(case00.caracteristique == TypePions.Vide);
        assertTrue(case00.couleur == Couleur.BLANC);
        Pions case01 = determineCase(0,1);
        assertTrue(case01.couleur == Couleur.NOIR);
        Pions case11 = determineCase(1,1);
        assertTrue(case11.couleur == Couleur.BLANC);
        Pions case54 = determineCase(5,4);
        assertTrue(case54.couleur == Couleur.NOIR);
    }

    Pions[][] initialiserPions(){
        Pions [][] echiquier = new Pions[8][8];
        for (int ligne=0;ligne<length(echiquier,1);ligne++){
            for (int colonne=0;colonne<length(echiquier,2);colonne++){   
                boolean estCaseFoncee =(ligne+colonne) % 2 !=0;
                if(ligne<2 && estCaseFoncee){
                    echiquier[ligne][colonne] = newPion(TypePions.Pion, Couleur.NOIR);
                }else if(ligne>5 && estCaseFoncee){
                    echiquier[ligne][colonne] = newPion(TypePions.Pion, Couleur.BLANC);
                }else{
                    echiquier[ligne][colonne] = determineCase(ligne, colonne);
                }
            }
        }
        return echiquier;
    }

    void test_initialiserPions(){
        Pions[][] plateau = initialiserPions();
        assertTrue(plateau[0][1].caracteristique ==TypePions.Pion);
        assertTrue(plateau[0][1].couleur ==Couleur.NOIR);
        assertTrue(plateau[0][0].caracteristique ==TypePions.Vide);

        assertTrue(plateau[3][3].caracteristique ==TypePions.Vide);
        assertTrue(plateau[4][2].caracteristique ==TypePions.Vide);

        assertTrue(plateau[6][1].caracteristique == TypePions.Pion);
        assertTrue(plateau[6][1].couleur == Couleur.BLANC);

    }
        
    String toString(Pions p){
        String s ="";
        if(p.caracteristique == TypePions.Pion){
            if(p.couleur == Couleur.BLANC){
                s+="♟";
            }else{
                s+= "♙";
            }
        }else if(p.caracteristique == TypePions.Reine){
            if(p.couleur == Couleur.BLANC){
                s+="♛";
            }else{
                s+= "♕";
            }
        }else{
            s+=" ";
        }
        return s;
    }

    void test_toStringPion(){
        Pions p1 = newPion(TypePions.Pion,Couleur.BLANC);
        assertTrue(equals("♟",toString(p1)));
        Pions p2 = newPion(TypePions.Pion,Couleur.NOIR);
        assertTrue(equals("♙",toString(p2)));
        Pions p3 = newPion(TypePions.Reine, Couleur.BLANC);
        assertTrue(equals("♛",toString(p3)));
        Pions p4 = newPion(TypePions.Reine,Couleur.NOIR);
        assertTrue(equals("♕",toString(p4)));
        Pions p5 = newPion(TypePions.Vide,Couleur.BLANC);
        assertTrue(equals(" ",toString(p5)));
    }

    String toString(Pions[][] plateau){
        String separateur ="  +---+---+---+---+---+---+---+---+\n";
        String plat = "    A   B   C   D   E   F   G   H\n" + separateur;
        for(int ligne=0;ligne<length(plateau,1);ligne++){
            plat += (ligne+1)+" |";
            for(int colonne=0;colonne<length(plateau,2);colonne++){
                plat+=" "+toString(plateau[ligne][colonne]) + " |";
            }
            plat+= " "+(ligne+1)+"\n"+separateur;
        }
        plat+="    A   B   C   D   E   F   G   H\n";
        return plat;
    }

    void test_toStringPlateau(){
        Pions[][] plateau = initialiserPions();
        String obtenu = toString(plateau);
        String separateur = "  +---+---+---+---+---+---+---+---+\n";
        String attendu = "    A   B   C   D   E   F   G   H\n";
        attendu += separateur;
        attendu += "1 |   | ♙ |   | ♙ |   | ♙ |   | ♙ | 1\n";
        attendu += separateur;
        attendu += "2 | ♙ |   | ♙ |   | ♙ |   | ♙ |   | 2\n";
        attendu += separateur;
        attendu += "3 |   |   |   |   |   |   |   |   | 3\n";
        attendu += separateur;
        attendu += "4 |   |   |   |   |   |   |   |   | 4\n";
        attendu += separateur;
        attendu += "5 |   |   |   |   |   |   |   |   | 5\n";
        attendu += separateur;
        attendu += "6 |   |   |   |   |   |   |   |   | 6\n";
        attendu += separateur;
        attendu += "7 |   | ♟ |   | ♟ |   | ♟ |   | ♟ | 7\n";
        attendu += separateur;
        attendu += "8 | ♟ |   | ♟ |   | ♟ |   | ♟ |   | 8\n";
        attendu += separateur;
        attendu += "    A   B   C   D   E   F   G   H\n";
        assertTrue(equals(obtenu, attendu));
    }
    
    void afficherPlateau(Pions [][] plateau){
        println(toString(plateau));
    }

    char toUpperCase(char c){
        if(c>='a' && c<='z'){
            c =(char)(c-32);
        }
        return c;
    }

    void test_toUpperCaseChar(){
        assertTrue(toUpperCase('a') == 'A');
        assertTrue(toUpperCase('Q') == 'Q');
        assertTrue(toUpperCase(' ') == ' ');
    }

    boolean saisieCoordoneeValide(String position){
        if(length(position)<2){
            return false;
        }
        char lettre = toUpperCase(charAt(position,0));
        char chiffre = charAt(position,1);
        if((lettre >='A') && (lettre <='H') &&(chiffre >='1') &&(chiffre <='8')){
            return true;
        }
        return false;
    }

    void test_saisieCoordoneeValide(){
        assertTrue(saisieCoordoneeValide("A1"));
        assertFalse(saisieCoordoneeValide("1"));
        assertFalse(saisieCoordoneeValide("")); 
        assertFalse(saisieCoordoneeValide("AAAAA"));
    }

    int[] coordonneToIndice(String position){
        char lettre = toUpperCase(charAt(position,0));
        char chiffre = charAt(position,1);
        int idxColonne =(int)(lettre -'A');
        int idxLigne =(int)(chiffre -'1');   
        return new int[]{idxLigne,idxColonne};
    }

    void test_coordonneToIndice(){
        int[] indicesA1 = coordonneToIndice("A1");
        assertTrue(indicesA1[0] == 0);
        assertTrue(indicesA1[1] == 0);
        int[] indicesH8 = coordonneToIndice("H8");
        assertTrue(indicesH8[0] == 7);
        assertTrue(indicesH8[1] == 7);
        int[] indicesD4 = coordonneToIndice("D4");
        assertTrue(indicesD4[0] == 3);
        assertTrue(indicesD4[1] == 3);
    }

    boolean estBonPion(Joueur pion,Pions[][] tab,int idxLigne,int idxColonne){
        boolean estBon = false;
        Pions pionCase = tab[idxLigne][idxColonne];
        if(pionCase.couleur == pion.couleur){
            if(pionCase.caracteristique != TypePions.Vide){
                estBon= true;
            }
        }
        return estBon;
    }

    void test_estBonPion(){
        Joueur j1 = newJoueur("Ouss",Couleur.BLANC);
        Joueur j2 = newJoueur("Birame",Couleur.NOIR);
        Pions[][] plateau = initialiserPions();
        assertTrue(estBonPion(j1,plateau,6,1)); 
        assertFalse(estBonPion(j1,plateau, 0,1));
        assertTrue(estBonPion(j2, plateau, 0, 1));
        assertFalse(estBonPion(j1, plateau, 3, 3));
    }

    int[] selectionnerPionDepart(Pions[][] plateau,Joueur j){
        String position;
        int[] indices = new int[2];
        boolean saisie = false;
        println(j.nom +" choisis le pion à déplacer (ex: C2) : ");
        do{
            position = readString();
            if(saisieCoordoneeValide(position)){
                indices = coordonneToIndice(position);
                int idxLigne = indices[0];
                int idxColonne = indices[1];
                if(estBonPion(j,plateau,idxLigne,idxColonne)) {
                    saisie = true;
                }else{
                    println("Ce n'est pas un pion de votre couleur, ou la case est vide. Réessayez : ");
                }
            }else{
                println("Coordonnée invalide. Entrez une lettre (A-H) et un chiffre (1-8) : ");
            }
        }while(!saisie);
        return coordonneToIndice(position);
    }

    void test_selectionnerPionDepart(){
        Pions[][] plateau = initialiserPions();
        Joueur j1 = newJoueur("Ouss",Couleur.BLANC);
        println("1. Tapez 'Z9' (False)");
        println("2. Tapez 'A1' (Mauvais pion)");
        println("3. Tapez 'B7' (True)");
        int[] coord = selectionnerPionDepart(plateau,j1);
        assertTrue(coord[0] == 6);
        assertTrue(coord[1] == 1);
    }

    int[] selectionnerPionArriver(Pions[][] plateau, Joueur j){
        String position;
        int[] indices = new int[2];
        boolean saisie = false;
        println(j.nom +", choisis la case d'arrivée (ex: D3) : "); 
        do {
            position = readString();
            if(saisieCoordoneeValide(position)){
                indices = coordonneToIndice(position);
                int idxLigne = indices[0];
                int idxColonne = indices[1];
                Pions caseVisee = plateau[idxLigne][idxColonne];                
                if(caseVisee.caracteristique == TypePions.Vide){
                    saisie = true;
                }else if(caseVisee.couleur != j.couleur){
                    saisie = true; 
                }else{
                    println("Tu ne peux pas aller sur une case occupée par ton propre pion ! Réessaie : ");
                }

            }else{
                println("Coordonnée invalide. Entrez une lettre (A-H) et un chiffre (1-8) : ");
            }
        }while(!saisie);
        return indices;
    }

    void test_selectionnerPionArriver(){
        Pions[][] plateau = initialiserPions();
        Joueur j1 = newJoueur("Ouss",Couleur.BLANC);
        println("1. Tapez 'B7' (False)");
        println("2. Tapez 'A1' (True)");
        int[] coord = selectionnerPionArriver(plateau,j1);
        assertTrue(coord[0] == 0);
        assertTrue(coord[1] == 0);
    }

    boolean estDeplacementValidePion(Pions[][] plateau,int lDep,int cDep,int lArr,int cArr){
        Pions pion =plateau[lDep][cDep];
        boolean Haut =(lArr ==lDep-1);
        boolean Bas  =(lArr ==lDep+1);
        boolean bonneColonne =(cArr ==cDep) || (cArr ==cDep-1) || (cArr ==cDep +1);
        if(!bonneColonne){
            return false;
        }
        if(pion.couleur == Couleur.BLANC){
            if(Haut){
                return true;
            }
        }else{ 
            if(Bas){
                return true;
            }
        }
        return false;
    }
    
    void test_estDeplacementValidePion(){
        Pions[][] plateau = initialiserPions();
        assertTrue(estDeplacementValidePion(plateau,6,1,5,2));
        assertTrue(estDeplacementValidePion(plateau,6,1,5,1));
        
        assertFalse(estDeplacementValidePion(plateau,6,1,7,1));
        assertFalse(estDeplacementValidePion(plateau,6,1,4,1));

        assertTrue(estDeplacementValidePion(plateau,1,0,2,1));
        assertFalse(estDeplacementValidePion(plateau,1,0,0,0));
    }

    int abs(int valeur){
        if(valeur<0){
            return -valeur;
        }
        return valeur;
    }

    void test_abs(){
        assertEquals(5,abs(5));
        assertEquals(5,abs(-5));
        assertEquals(0,abs(0));
        assertEquals(213,abs(-213));
    }
    
    
    boolean cheminLibre(Pions[][] plateau,int lDep,int cDep,int lArr,int cArr){
        int directionLigne =0;
        int directionColonne =0; 
        if(lArr>lDep){
            directionLigne =1;
        }     
        if(lArr<lDep){
            directionLigne =-1;
        }
        if(cArr>cDep){
            directionColonne =1;
        }
        if(cArr<cDep){
            directionColonne =-1;
        }
        int ligneActuelle =lDep +directionLigne;
        int colonneActuelle =cDep +directionColonne;
        while(ligneActuelle !=lArr || colonneActuelle !=cArr){
            if(plateau[ligneActuelle][colonneActuelle].caracteristique != TypePions.Vide){
                return false;
            }
            ligneActuelle = ligneActuelle + directionLigne;
            colonneActuelle = colonneActuelle + directionColonne;
        }
        return true;
    }

    void test_cheminLibre(){
        Pions[][] plateau = new Pions[8][8];
        for(int i=0;i<8; i++){
            for(int j=0;j<8;j++){
                plateau[i][j] = newPion(TypePions.Vide,Couleur.BLANC);
            }
        }
        assertTrue(cheminLibre(plateau, 0, 0, 3, 3));
        plateau[1][1] = newPion(TypePions.Pion, Couleur.NOIR);
        assertFalse(cheminLibre(plateau, 0, 0, 3, 3));
    }

    boolean estDeplacementValideReine(Pions[][] plateau,int lDep,int cDep,int lArr,int cArr){
        int diffL = abs(lArr -lDep);
        int diffC = abs(cArr -cDep);
        boolean estDiagonale =(diffL == diffC);
        boolean estDroit = (diffL ==0 || diffC ==0);
        if(!estDiagonale && !estDroit){
            return false; 
        }
        if(diffL ==0 && diffC ==0){
            return false;
        }
        if(!cheminLibre(plateau,lDep,cDep,lArr,cArr)){
            return false;
        }   
        return true;
    }

    void test_estDeplacementValideReine(){
    Pions[][] plateau = new Pions[8][8];
    for(int i=0;i<8;i++){
        for(int j=0;j<8;j++){
            plateau[i][j] = newPion(TypePions.Vide,Couleur.BLANC);
        }
    }
    assertTrue(estDeplacementValideReine(plateau,0,0,4,4));
    assertTrue(estDeplacementValideReine(plateau,0,0,0,5));
    assertFalse(estDeplacementValideReine(plateau,0,0,2,1));
}
    
    boolean estDeplacementValide(Pions[][] plateau,int lDep,int cDep,int lArr,int cArr){
        Pions pion = plateau[lDep][cDep];
        if(pion.caracteristique == TypePions.Reine){
            return estDeplacementValideReine(plateau,lDep,cDep,lArr,cArr);
        }else{
            return estDeplacementValidePion(plateau,lDep,cDep,lArr,cArr);
        }
    }

    void test_estDeplacementValide(){
        Pions[][] plateau = new Pions[8][8];
        for(int i=0; i<8; i++){
            for(int j=0; j<8; j++){
                plateau[i][j] = determineCase(i,j);
            }
        }
        plateau[6][1] = newPion(TypePions.Pion,Couleur.BLANC);
        assertTrue(estDeplacementValide(plateau,6,1,5,1));
        plateau[4][4] = newPion(TypePions.Reine,Couleur.BLANC);
        assertTrue(estDeplacementValide(plateau,4,4,4,7));
    }
    

    boolean possedeReine(Pions[][] plateau,Couleur couleurJoueur){
        boolean possedeReine= false;
        for(int ligne=0;ligne<length(plateau,1);ligne++){
            for(int colonne =0;colonne<length(plateau,2);colonne++){
                Pions p = plateau[ligne][colonne];
                if(p.caracteristique == TypePions.Reine && p.couleur == couleurJoueur){
                    possedeReine= true;
                }
            }
        }
        return possedeReine;
    }

    void test_possedeReine(){
        Pions[][] plateau = initialiserPions();
        assertFalse(possedeReine(plateau,Couleur.BLANC));
        plateau[4][4] =newPion(TypePions.Reine,Couleur.BLANC);
        assertTrue(possedeReine(plateau,Couleur.BLANC));
    }

    void effectuerMouvement(Pions[][] plateau,int lDep,int cDep,int lArr,int cArr){
        plateau[lArr][cArr]= plateau[lDep][cDep];
        plateau[lDep][cDep]= determineCase(lDep,cDep);
        Pions pionDeplace= plateau[lArr][cArr];
        if(pionDeplace.caracteristique == TypePions.Pion){
            boolean atteintBout = (pionDeplace.couleur == Couleur.BLANC && lArr == 0) || (pionDeplace.couleur == Couleur.NOIR && lArr == 7);
            if(atteintBout){
                if(!possedeReine(plateau, pionDeplace.couleur)){
                    pionDeplace.caracteristique = TypePions.Reine;
                    println("👑 PROMOTION ! Une REINE voit le jour !");
                }else{
                    println("❌ Pas de promotion : Vous possédez déjà une Reine active !");
                    println();
                    println("   Votre pion reste un soldat valeureux !");
                }
            }
        }
    }

    void test_effectuerMouvement(){
        Pions[][] plateau = initialiserPions();
        effectuerMouvement(plateau,6,1,5,1);
        assertTrue(plateau[5][1].caracteristique ==TypePions.Pion);
        assertTrue(plateau[6][1].caracteristique ==TypePions.Vide);
    }

   Question[] chargerQuestions(String theme,String nomFichier){
        String chemin = "../ressources/Questions/"+theme+"/" +nomFichier;
        CSVFile fichier = loadCSV(chemin);
        Question[] tabQST = new Question[rowCount(fichier)];
        for(int i = 0;i<rowCount(fichier);i++){
            String qst = getCell(fichier,i,0);
            String prop1 = getCell(fichier,i,1);
            String prop2= getCell(fichier,i,2);
            String prop3= getCell(fichier, i,3);
            String rep= getCell(fichier,i,4);
            tabQST[i] = newQuestion(qst,prop1,prop2,prop3,rep);
        }
        return tabQST;
    }

    void test_chargerQuestions(){
        Question[] qst = chargerQuestions("CultureGénérale","qstFacile.csv");
        assertTrue(length(qst)>0);
        assertFalse(equals(qst[0].qst,""));
    }

   boolean poserQuestion(Question[] fichier){
        println("-----------------------------------");
        int alea = (int)(random()*length(fichier));
        Question q = fichier[alea];
        println("❓ QUIZ : "+q.qst);
        println("   1) " +q.prop1);
        println("   2) " +q.prop2);
        println("   3) " +q.prop3);
        println("⚠️  Tu as 20 secondes pour répondre !");
        print("Quel est votre choix(1, 2 ou 3) : ");
        long debut = getTime();
        String choixUtilisateur = readString();
        long fin = getTime();
        if(!chrono(debut,fin)){
            println("Même si ta réponse était correcte, vous avez été trop lent !");
            return false;
        }
        String reponseChoisie = "";
        if(equals(choixUtilisateur,"1")){
            reponseChoisie =q.prop1;
        }else if(equals(choixUtilisateur,"2")){
            reponseChoisie= q.prop2;
        }else if(equals(choixUtilisateur,"3")){
            reponseChoisie = q.prop3;
        }else{
            println("⚠️ Erreur : Il faut taper 1, 2 ou 3.");
        }
        if(equals(reponseChoisie,q.rep)){
            println("✅ Bonne réponse !");
            afficherAnim("../ressources/animations/BonneRéponse.txt");
            return true;
        }else{
            println("❌ Raté ! La bonne réponse était : " +q.rep);
            afficherAnim("../ressources/animations/MauvaiseRéponse.txt");
            return false;
        }
    }

    void test_poserQuestion(){
        Question[] questionsTest = new Question[1];
        questionsTest[0] = newQuestion("Quelle est la capitale de la France ?", "Paris", "Lyon", "Marseille", "Paris");
        boolean resultat = poserQuestion(questionsTest);
        if(resultat){
            assertTrue(resultat);
        }else{
            assertFalse(resultat);
        }
    }

    boolean estNumerique(String s) {
        if(length(s) ==0){
            return false;
        }
        for(int i =0;i<length(s);i++) {
            char c = charAt(s,i);
            if (c<'0' || c>'9'){
                return false;
            }
        }
        return true;
    }

    void test_estNumerique(){
        assertTrue(estNumerique("123"));
        assertTrue(estNumerique("0"));
        assertFalse(estNumerique("12a3"));
        assertFalse(estNumerique("abc"));
        assertFalse(estNumerique(""));
        assertFalse(estNumerique("12 3"));
        assertFalse(estNumerique("!"));
    }

    String choixTheme(){
        int choix=-1;
        String dossier = "../ressources/Questions";
        String[] themes = getAllFilesFromDirectory(dossier); 
        println("📚 CHOISISSEZ VOTRE THÈME DE QUIZ :");
        for(int i=0; i<length(themes);i++){
            println("[" + i + "] " +themes[i]);
        }
        do{
            print("Entrez le numéro du thème : ");
            String saisie = readString();
            if(length(saisie)>0){
                if(estNumerique(saisie)){
                    choix = stringToInt(saisie);
                    if(choix < 0 || choix >= length(themes)){
                        println("⚠️ Ce numéro n'est pas dans la liste ! (0 à " +(length(themes)-1)+")");
                        choix =-1;
                    }
                }else{
                    println("⚠️ Erreur : Veuillez entrer un nombre");
                }
            }else{
                println("⚠️ Erreur : Aucune saisie !");
            }
        }while(choix == -1);
        return themes[choix];
    }
    
    void test_choixTheme(){
        String dossier = "../ressources/Questions";
        String[] themes = getAllFilesFromDirectory(dossier);
        assertTrue(length(themes)>0);
        assertFalse(equals(themes[0],""));
        assertEquals("AniméManga",themes[0]);
        assertEquals("CultureGénérale",themes[1]);
        
    }


   String questionDifficulte(int nbReussi){
        if(nbReussi<8){
            return "qstFacile.csv";
        }
        if(nbReussi<15){
            return "qstMoyen.csv";
        }
        return "qstDifficile.csv";
    }

    void test_questionDifficute(){
        assertEquals("qstFacile.csv",questionDifficulte(1));
        assertEquals("qstMoyen.csv",questionDifficulte(13));
        assertEquals("qstDifficile.csv",questionDifficulte(24));
    }

    
    Joueur aleaJoueur(Joueur j1, Joueur j2){
        int alea = (int)(random()*2);
        if(alea == 1){
            return j1;
        }else{
            return j2;
        }
    }

    void test_aleaJoueur(){
        Joueur j1 = newJoueur("Oussama", Couleur.BLANC);
        Joueur j2 = newJoueur("Birame", Couleur.NOIR);
        Joueur choisi = aleaJoueur(j1,j2);
        if(choisi ==j1){
            assertTrue(choisi ==j1);
            assertFalse(choisi ==j2);
        }else{
             assertTrue(choisi == j2);
             assertFalse(choisi == j1);
        }
    }
    
    boolean partieFini(Pions [][] plateau){
        boolean estFini = false;
        int nbNoir=0;
        int nbBlanc=0;
        for(int idxLigne = 0;idxLigne<length(plateau,1);idxLigne++){
            for(int idxColonne=0;idxColonne<length(plateau,2);idxColonne++){
                Pions p = plateau[idxLigne][idxColonne];
                if(p.caracteristique != TypePions.Vide){
                    if(p.couleur == Couleur.NOIR){
                        nbNoir++;
                    }else if(p.couleur == Couleur.BLANC){
                        nbBlanc++;
                    }
                }
            }
        }
        if((nbNoir ==0)||(nbBlanc ==0)){
            estFini = true;
        }
        return estFini;
    }

    void test_partieFini(){
        Pions[][] plateauInitial = initialiserPions();
        assertFalse(partieFini(plateauInitial));
        Pions[][] plateauVide = new Pions[8][8];
        for (int ligne = 0;ligne<8;ligne++) {
            for (int colonne = 0;colonne<8;colonne++){
                plateauVide[ligne][colonne] = newPion(TypePions.Vide,Couleur.BLANC);
            }
        }
        plateauVide[0][1] = newPion(TypePions.Pion,Couleur.NOIR);
        assertTrue(partieFini(plateauVide));
    }

    String afficheNiveau(String niveau){
        String nv = "";
        if(equals(niveau,"qstFacile.csv")){
            nv="Facile";
        }else if(equals(niveau,"qstMoyen.csv")){
            nv = "Moyen";
        }else{
            nv = "Difficile";
        }
        return nv;
    }

    void test_AfficheNiveau(){
        assertEquals("Facile",afficheNiveau("qstFacile.csv"));
        assertEquals("Moyen",afficheNiveau("qstMoyen.csv"));
        assertEquals("Difficile",afficheNiveau("qstDifficile.csv"));
    }


    boolean peutAbandonner(int nbTour,String rep){
        return(nbTour >= 8 && equals(toUpperCase(rep),"O"));
    }

    boolean abandon(Joueur j,int nbTour){
        if(nbTour >= 8){
            println("🏳️  "+j.nom +", voulez-vous abandonner la partie ?");
            println("   > Tapez 'O' pour OUI");
            println("   > Appuyez sur ENTREE pour continuer le combat !"); 
            String rep = readString();
            if(peutAbandonner(nbTour,rep)){
                afficherAnim("../ressources/animations/abandon.txt");
                return true;
            }
        }
        return false;
    }

    void test_peutAbandonner(){
        assertTrue(peutAbandonner(8,"O"));
        assertTrue(peutAbandonner(8,"o")); 
        assertFalse(peutAbandonner(6,"O"));
        assertFalse(peutAbandonner(8,"N"));
        assertFalse(peutAbandonner(8,""));
    }

    void effacerEcran(){
        for(int i =0;i<30;i++){
            println();
        }
    }
    
    void test_effacerEcran(){
        effacerEcran();
        assertTrue(true);
    }

    void espace(){
        for(int i=0;i<5;i++){
            println();
        }
    }

    void test_espace(){
        espace();
        assertTrue(true);
    }

    boolean chrono(long debut,long fin){
        long tempsEcoule =(fin - debut) / 1000;
        if(tempsEcoule >20){
            println("⏰ Temps écoulé : " +tempsEcoule +"s trop tard !");
            return false;
        }
        println("⏱️  Temps : " + tempsEcoule + "s");
        return true;
    }

    void test_chrono(){
        assertTrue(chrono(1000,16000));
        assertFalse(chrono(1000,26000));
        assertTrue(chrono(0, 20000));
    }
    
    void algorithm(){
        espace();
        afficherAnim("../ressources/animations/Bienvenue.txt");
        espace();
        afficherAnim("../ressources/animations/nomJeu.txt");
        println();
        println();
        bienvenue();
        presentation();
        Pions[][] plateau = initialiserPions();
        String themeChoisi = choixTheme();
        println("✅ Thème validé : " + themeChoisi);
        continuer();
        afficherAnim("../ressources/animations/nomJeu.txt");
        println();
        afficherPlateau(plateau);
        println("L'armée des Blancs ♟ attend son général. Quel est votre nom ?");;
        Joueur j1 = newJoueur(readString(),Couleur.BLANC);
        println("C'est au tour des Noirs ♙ de choisir leur meneur. Qui êtes-vous ?");
        Joueur j2 = newJoueur(readString(),Couleur.NOIR);
        println("Voyons voir qui va commencer cette partie ?");
        Joueur joueurActuel = aleaJoueur(j1,j2);
        println();
        println("C'est a "+ joueurActuel.nom + " de commencer !");
        println("Prêts pour le duel ? Appuyez sur Entrée pour commencer !");
        readString();
        int nbQstReussi = 0;
        boolean jeu =true;
        int nbTour = 0;

        while(jeu){
            effacerEcran();
            nbTour++;
            println("--------------------------------------------------");
            afficherPlateau(plateau);
            println(">>> AU TOUR DE : " + joueurActuel.nom+" ("+joueurActuel.couleur+")");
            if(abandon(joueurActuel,nbTour)){
                Joueur vainqueur;
                jeu = false;
                if(joueurActuel == j1 ){
                    vainqueur = j2;
                }else{
                    vainqueur =j1;
                }
                println("Le commandant "+vainqueur.nom+" a gagné cette guerre !");
            }else{
            String difficulte = afficheNiveau(questionDifficulte(nbQstReussi));
            println("🛡️ Difficulté " +difficulte);
            println("⚔️ Tour numero "+nbTour);
            Question[] qstTour = chargerQuestions(themeChoisi,questionDifficulte(nbQstReussi));
            if(poserQuestion(qstTour)){
                nbQstReussi++;
                boolean coupValide = false;
                while(!coupValide){
                    int[] dep = selectionnerPionDepart(plateau,joueurActuel);
                    int[] arr = selectionnerPionArriver(plateau,joueurActuel);
                    if(estDeplacementValide(plateau, dep[0], dep[1], arr[0], arr[1])){
                        effectuerMouvement(plateau, dep[0], dep[1], arr[0], arr[1]);
                        coupValide = true;
                    }else{
                        println("🚫 Mouvement impossible ! Vérifiez les règles :)");
                    }
                }
                if(partieFini(plateau)){
                    jeu = false;
                    afficherPlateau(plateau);
                    println("🏆 VICTOIRE DE " + joueurActuel.nom + " !!!");
                    afficherAnim("../ressources/animations/FinPartie.txt");
                }
            }else{
                readString();
            }
            if(joueurActuel == j1){
                joueurActuel = j2;
            }else{
                joueurActuel = j1;
            }
        }
        }
    }
}
