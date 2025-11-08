/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author HP
 */
public class Abonnement {
    private int id;
    private String libelle;
    private int dureeMois;
    private String prixMensuel;

    public Abonnement(int id, String libelle, int dureeMois, String prixMensuel) {
        this.id = id;
        this.libelle = libelle;
        this.dureeMois = dureeMois;
        this.prixMensuel = prixMensuel;
    }

    public Abonnement(String libelle, int dureeMois, String prixMensuel) {
        this.libelle = libelle;
        this.dureeMois = dureeMois;
        this.prixMensuel = prixMensuel;
    }
    

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public int getDureeMois() { return dureeMois; }
    public void setDureeMois(int dureeMois) { this.dureeMois = dureeMois; }
    public String getPrixMensuel() { return prixMensuel; }
    public void setPrixMensuel(String prixMensuel) { this.prixMensuel = prixMensuel; }
}
