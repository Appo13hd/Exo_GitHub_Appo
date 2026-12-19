package tppressing;

/*
 * TPPressing
 * HENNER-DEBLADIS Appoline
 * LUCAS Maxenn
 * Groupe HB
 * Novembre 2026
 */

/**
 *
 * @author Appoline
 */


//abstraite : on cree toujours une prestation express, standard ou intensive, jamais une prestation tout court, donc on interdit new Prestation(...)

public abstract class Prestation {
    
    
     //attributs
    private char categorie;     //categorie du vetement : A (leger), B (poids moyen) ou C (lourd)

    //constructeur
    public Prestation(char categorie) {
        this.categorie = categorie;
    }


    public char getCategorie() {
        return categorie;
    }

    //pas abstraite : la categorie s'affiche pareil pour les 3 prestations, donc on l'ecrit une seule fois ici et les sous-classes ajoutent le reste avec super.toString()
    
    @Override

    public String toString() {
        return "categorie " + categorie;
    }

    
    //pas abstraite : le lavage a le meme prix pour les 3 prestations, donc on ecrit le calcul une seule fois ici (l'intensive ajoute juste la majoration)
    
    //prix du lavage 
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][categorie - 'A'];
    }

    
    //pas abstraite : le sechage a le meme prix pour les 3 prestations, donc on ecrit le calcul une seule fois ici et les sous-classes en heritent
    
    //prix du sechage 
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][categorie - 'A'];
    }
    
    
    //pas abstraite : le repassage a le meme prix pour les 3 prestations, donc on ecrit le calcul une seule fois ici et les sous-classes en heritent

    //prix du repassage 
    public double repassage(double[][] tabTarifs) {
        return tabTarifs[3][categorie - 'A'];
    }

    
    //pas abstraite : les 3 prestations ont toutes un lavage et un sechage, donc on ecrit ce calcul une seule fois ici et les sous-classes ajoutent le reste avec super.nettoyage()
    
    //prix total 
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs);
    }
    
    
    //pas abstraite : la categorie s'ecrit pareil pour les 3 prestations, donc on l'ecrit une seule fois ici et les sous-classes ajoutent le reste avec super.versFichier()
    
    public String versFichier() {
        return "" + categorie;
    }
    
}
