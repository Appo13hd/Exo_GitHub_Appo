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

public class PrestationIntensive extends PrestationStandard {


    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};

    //attribut
    private int typeTache;  //type de la tache (1 : sueur, 2 : vin, 3 : graisse, 4 : encre)

    //constructeur
    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    @Override
    public String toString() {
        return "Prestation intensive, categorie " + getCategorie() + ", tache de type " + typeTache;
    }


    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }

    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }
    
    public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }
    
}
