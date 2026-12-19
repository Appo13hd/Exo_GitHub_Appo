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
public class PrestationExpress extends Prestation {
    
     //nouvel attribut
    private boolean repassage;  //true si le vetement doit etre repasse, false sinon

    //constructeur
    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    @Override
    public String toString() {
        String ch = "Prestation express, " + super.toString();
        if (repassage) {
            ch += ", avec repassage";
        } else {
            ch += ", sans repassage";
        }
        return ch;
    }

    public double nettoyage(double[][] tabTarifs) {
        double prix = super.nettoyage(tabTarifs);
        if (repassage) {
            prix += repassage(tabTarifs);
        }
        return prix;
    }
    
    public String versFichier() {
        return super.versFichier() + " : " + repassage;
    }
    
    
}
