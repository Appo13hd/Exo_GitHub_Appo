/*
 * TPPressing
 * HENNER-DEBLADIS Appoline
 * LUCAS Maxenn
 * Groupe HB
 * Novembre 2026
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author Appoline
 */
public class TPPressing {
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {

        /* Client c1 = new Client("Toto", "01");
        System.out.println(c1);
        Prestation p = new Prestation('A');
        System.out.println(p);
         */
        double[][] tarifs = {
            {8, 12, 14}, //lavage
            {4, 4.20, 4.40}, //sechage
            {3, 4.50, 5.25}, //detachage
            {5, 5, 8} //repassage
        };
        Etablissement e = new Etablissement("Pressing EPF", tarifs);
        e.depuisFichierClients();
        e.depuisFichierDepots();
//        Client c1 = e.ajouter("henner", "0688888888", "henner.appo@epfedu.fr");
//        Client c2 = e.ajouter("lucas", "0699999999");

//        System.out.println(e.ajouter(c2, 'A', true));   //17.0
//        System.out.println(e.ajouter(c1, 'B'));         //25.7 
//        System.out.println(e.ajouter(c1, 'A', 1));      //21.1 
        //e.afficher();
        //e.lister(LocalDate.now());
        //e.lister("lucas", "0699999999", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31));
        //e.deposer();
        //e.retirer();
        
        //menu 
        
        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.println("1 : deposer");
            System.out.println("2 : retirer");
            System.out.println("3 : lister les depots d'une date");
            System.out.println("4 : lister les depots d'un client entre deux dates");
            System.out.println("5 : afficher");
            System.out.println("0 : quitter");
            choix = sc.nextInt();

            switch (choix) {
                case 1 -> e.deposer(sc);
                case 2 -> e.retirer(sc);
                case 3 -> {
                    System.out.println("Date (aaaa-mm-jj) :");
                    e.lister(LocalDate.parse(sc.next()));
                }
                case 4 -> {
                    System.out.println("Nom :");
                    String nom = sc.next();
                    System.out.println("Telephone :");
                    String tel = sc.next();
                    System.out.println("Date debut (aaaa-mm-jj) :");
                    LocalDate deb = LocalDate.parse(sc.next());
                    System.out.println("Date fin (jaaaa-mm-jj) :");
                    LocalDate fin = LocalDate.parse(sc.next());
                    e.lister(nom, tel, deb, fin);
                }
                case 5 -> e.afficher();
            }
        } while (choix != 0);
        
        
        
        
        e.versFichierClients();
        e.versFichierDepots();
    }

}

