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

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.time.LocalDate;

public class Etablissement {
    
    private static final String FICH_CLIENTS="FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDepots.txt";
    
private String nom;             
    private int nbreClients;        //nombre de clients
    private int nbreDepots;         //nombre de depots
    private Client[] tabClients;    //tableau des clients
    private Depot[] tabDepots;      //tableau des depots
    private double[][] tabTarifs;   //tableau des tarifs
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 100;

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        nbreClients = 0;
        nbreDepots = 0;
        tabClients = new Client[MAX_CLIENTS];
        tabDepots = new Depot[MAX_DEPOTS];
    }

    public void afficher() {
        System.out.println("Etablissement : " + nom);
        System.out.println("Clients :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }
        System.out.println("Depots :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }
    
}

    //ajoute un client sans email
    public Client ajouter(String nom, String tel) {
        return ajouter(nom, tel, "");
    }

    //ajoute un client avec email
    public Client ajouter(String nom, String tel, String email) {
        Client c = new Client(nom, tel, email);
        tabClients[nbreClients] = c;
        nbreClients++;
        for (int i = nbreClients -1 ; i > 0; i--) {
            if (tabClients[i - 1].placerApres(tabClients[i])) {
                Client temp = tabClients[i];
                tabClients[i] = tabClients[i - 1];
                tabClients[i - 1] = temp;
            }
        }
        return c;
    }

    //cherche un client avec son nom et son tel, retourne null si pas trouve
    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }
    
    
        //ajoute un depot pour une prestation express, retourne le prix
    public double ajouter(Client client, char categorie, boolean repassage) {
        return ajouter(client, new PrestationExpress(categorie, repassage));
    }

    //ajoute un depot pour une prestation standard, retourne le prix
    public double ajouter(Client client, char categorie) {
        return ajouter(client, new PrestationStandard(categorie));
    }

    //ajoute un depot pour une prestation intensive, retourne le prix
    public double ajouter(Client client, char categorie, int typeTache) {
        return ajouter(client, new PrestationIntensive(categorie, typeTache));
    }
    
    
    
    //ajoute un depot a la fin du tableau (numero et date automatiques), retourne le prix
    private double ajouter(Client client, Prestation prest) {
        double prix = prest.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, prest, prix, LocalDateTime.now().withSecond(0).withNano(0));
        nbreDepots++;
        return prix;
    }
 
    
      
              
  public void versFichierClients() throws IOException {
    FileWriter fw = new FileWriter(FICH_CLIENTS);
    for (int i = 0; i < nbreClients; i++) {
        String a = tabClients[i].versFichier();
        fw.write(a + System.lineSeparator());
    }
    fw.close();
}  
    
  
 public void depuisFichierClients() throws FileNotFoundException, IOException {
    FileReader fr = new FileReader(FICH_CLIENTS);
    BufferedReader br = new BufferedReader(fr);
    String line = br.readLine();
    nbreClients = 0;
    while (line != null && !line.isBlank()) {
        String[] b = line.split(":");
        Client client = null;
        if (b.length == 2) {
            client = new Client(b[0], b[1]);
        } else {
            client = new Client(b[0], b[1], b[2]);
        }
        tabClients[nbreClients] = client;
        nbreClients++;
        line = br.readLine();
    }
    fr.close();
}
 
 
 public void deposer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nom du client :");
        String nomC = sc.next();
        System.out.println("Telephone :");
        String tel = sc.next();

        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Nouveau client. A-t-il un email ? (true/false)");
            boolean avecEmail = sc.nextBoolean();
            if (avecEmail) {
                System.out.println("Email :");
                c = ajouter(nomC, tel, sc.next());
            } else {
                c = ajouter(nomC, tel);
            }
        }
        
        int choix;
        do {
            System.out.println("Prestation : 1 express, 2 standard, 3 intensive, 0 fin");
            choix = sc.nextInt();
            if (choix != 0) {
                System.out.println("Categorie (A, B ou C) :");
                char cat = sc.next().charAt(0);
                double prix = 0;
                if (choix == 1) {
                    System.out.println("Repassage ? (true/false)");
                    prix = ajouter(c, cat, sc.nextBoolean());
                } else if (choix == 2) {
                    prix = ajouter(c, cat);
                } else if (choix == 3) {
                    System.out.println("Type de tache (1 sueur, 2 vin, 3 graisse, 4 encre) :");
                    prix = ajouter(c, cat, sc.nextInt());
                }
                System.out.println("Prix : " + prix + " euros");
            }
        } while (choix != 0);
    }
        
 
        
        
      public void retirer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nom du client :");
        String nomC = sc.next();
        System.out.println("Telephone :");
        String tel = sc.next();

        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Client inconnu");
        } else {
            System.out.println("Vetements a recuperer :");
            for (int i = 0; i < nbreDepots; i++) {
                if (tabDepots[i].getClient() == c && tabDepots[i].getDateR() == null) {
                    System.out.println(tabDepots[i]);
                    tabDepots[i].retirer();
                }
            }
        }
    }
      
      //affichage depots a une date donnee
       public void lister(LocalDate dateD) {
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i]);
            }
        }
    }

    //affichage depots client entre deux dates
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client c = rechercher(nom, tel);
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate d = tabDepots[i].getDateD().toLocalDate();
            if (tabDepots[i].getClient() == c) {
                if (!d.isBefore(dateDeb) && !d.isAfter(dateFin)) {
                    System.out.println(tabDepots[i]);
                }
            }
        }
    }
    
    
    public void versFichierDepots() throws IOException {
        FileWriter fw = new FileWriter(FICH_DEPOTS);          
        for (int i = 0; i < nbreDepots; i++) {                
            fw.write(tabDepots[i].versFichier() + "\n");      
        }
        fw.close();                                           
    }

    //depots depuis le fichier
    public void depuisFichierDepots() throws IOException {
        FileReader fr = new FileReader(FICH_DEPOTS);          
        BufferedReader br = new BufferedReader(fr);
        String ligne1 = br.readLine();                        
        while (ligne1 != null) {                              
            String[] l1 = ligne1.split(" : ");                
            String[] l2 = br.readLine().split(" : ");         
            String[] l3 = br.readLine().split(" : ");        

            Client c = rechercher(l2[0], l2[1]);              
            char cat = l3[0].charAt(0);                       
            double prix = Double.parseDouble(l3[l3.length - 1]); 

            //type de prestation
            Prestation p;
            if (l3.length == 2) {                            
                p = new PrestationStandard(cat);
            } else if (l3[1].equals("true") || l3[1].equals("false")) { 
                p = new PrestationExpress(cat, Boolean.parseBoolean(l3[1]));
            } else {                                          
                p = new PrestationIntensive(cat, Integer.parseInt(l3[1]));
            }

            //creation depot
            Depot d = new Depot(Integer.parseInt(l1[0]), c, p, prix, LocalDateTime.parse(l1[1])); 
            if (l1.length == 3) {                             
                d.setDateR(LocalDateTime.parse(l1[2]));
            }
            tabDepots[nbreDepots] = d;                        
            nbreDepots++;

            ligne1 = br.readLine();                           
        }
        fr.close();                                           
    }
        
        
}

