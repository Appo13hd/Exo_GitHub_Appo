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

import java.time.LocalDateTime;


public class Depot {
    
       //attributs
    private int num;                //numero du depot
    private Client client;          //client qui a depose le vetement
    private Prestation prest;       //prestation choisie
    private double prix;            //prix de la prestation
    private LocalDateTime dateD;    //jour et heure du depot
    private LocalDateTime dateR;    //jour et heure de la recuperation

    //constructeur
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }
    
        public LocalDateTime getDateD() {               //trier les depots par date
        return dateD;
    }
    
    @Override
    public String toString() {
        String ch = "Depot num " + num + " du " + dateD + " - " + client + " - " + prest
                + " - " + prix + " euros - ";
        if (dateR == null) {
            ch += "non recupere";
        } else {
            ch += "recupere le " + dateR;
        }
        return ch;
    }
 
    
    public Client getClient() {
        return client;
    }

    public LocalDateTime getDateR() {
        return dateR;
    }

    public void setDateR(LocalDateTime dateR) {
        this.dateR = dateR;
    }

    //enregistre le jour et l'heure de recuperation
    public void retirer() {
        dateR = LocalDateTime.now().withSecond(0).withNano(0);
    }

    //retourne les 3 lignes a ecrire dans le fichier
    public String versFichier() {
        String ch = num + " : " + dateD;
        if (dateR != null) {
            ch += " : " + dateR;
        }
        ch += "\n" + client.getNom() + " : " + client.getTel();
        ch += "\n" + prest.versFichier() + " : " + prix;
        return ch;
    } 
   
   
}

