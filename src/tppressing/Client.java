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
public class Client {

    //attributs
    private String nom;     //nom du client
    private String tel;     //numero de telephone
    private String email;   //adresse electronique

    //constructeurs
    public Client(String nom, String tel) {
        this(nom, tel, "");
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }

    @Override 
    
    public String toString() {
        String ch = nom + " (tel : " + tel;
        if (email != null && !email.equals("")) {   //pas d'email vide affiche
            ch += ", email : " + email;
        }
        return ch + ")";
    }
    
    //retourne true si le client correspond à l'objet appelant
    public boolean placerApres(Client autre) {
        if (nom.equals(autre.nom)) {
            return tel.compareTo(autre.tel) > 0;
        }
        return nom.compareTo(autre.nom) > 0;
    }
    
    
    public String versFichier() {
    String info = nom + ":" + tel;
    if (email != null && !email.equals("")) {
        info += ":" + email;
    }
    return info;
}

}
