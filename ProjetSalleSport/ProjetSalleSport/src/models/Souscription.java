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
public class Souscription {
    private int id;
    private int idAbonne;
    private int idAbonnement;
    private Date dateDebut;
    private Date dateFin;

    public Souscription(int id, int idAbonne, int idAbonnement, Date dateDebut, Date dateFin) {
        this.id = id;
        this.idAbonne = idAbonne;
        this.idAbonnement = idAbonnement;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    public Souscription(int idAbonne, int idAbonnement) {
        this.idAbonne = idAbonne;
        this.idAbonnement = idAbonnement;
    }
    
    

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdAbonne() { return idAbonne; }
    public void setIdAbonne(int idAbonne) { this.idAbonne = idAbonne; }
    public int getIdAbonnement() { return idAbonnement; }
    public void setIdAbonnement(int idAbonnement) { this.idAbonnement = idAbonnement; }
    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }
    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }
}
