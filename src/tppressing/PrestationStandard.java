/*
* TPPressing
 * HENNER-DEBLADIS Appoline
 * LUCAS Maxenn
 * Groupe HB
 * Novembre 2026
*/
package tppressing;

/**
 *
 * @author Appoline
 */

public class PrestationStandard extends Prestation {

    //constructeur
    public PrestationStandard(char categorie) {
        super(categorie);
    }


    public String toString() {
        return "Prestation standard, " + super.toString();
    }

    public double nettoyage(double[][] tabTarifs) {
        return detachage(tabTarifs) + super.nettoyage(tabTarifs) + repassage(tabTarifs);
    }

    
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][getCategorie() - 'A'];
    }
}
