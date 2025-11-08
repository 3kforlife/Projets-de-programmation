/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.util.Date;
/**
 *
 * @author HP
 */
public class Abonne {
    private int id;
    private String nom;
    private String prenom;
    private Date dateInscription;
    private String numeroTelephone;
    private String statutSouscription;

    // Constructeur
    public Abonne(String nom, String prenom, String numeroTelephone, String statutSouscription) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroTelephone = numeroTelephone;
        this.statutSouscription = statutSouscription;
    }

    public Abonne(int id, String nom, String prenom, Date dateInscription, String numeroTelephone, String statutSouscription) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateInscription = dateInscription;
        this.numeroTelephone = numeroTelephone;
        this.statutSouscription = statutSouscription;
    }

    public Abonne(String nom, String prenom, Date dateInscription, String numeroTelephone, String statutSouscription) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateInscription = dateInscription;
        this.numeroTelephone = numeroTelephone;
        this.statutSouscription = statutSouscription;
    }

    public Abonne(int id, String nom, String prenom, String numeroTelephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.numeroTelephone = numeroTelephone;
    }

    public Abonne(String nom, String prenom, String numeroTelephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroTelephone = numeroTelephone;
    }
    
    
    
    

    // Getters et setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public Date getDateInscription() { return dateInscription; }
    public void setDateInscription(Date dateInscription) { this.dateInscription = dateInscription; }
    public String getNumeroTelephone() { return numeroTelephone; }
    public void setNumeroTelephone(String numeroTelephone) { this.numeroTelephone = numeroTelephone; }
    public String getStatutSouscription() { return statutSouscription; }
    public void setStatutSouscription(String statutSouscription) { this.statutSouscription = statutSouscription; }
}
