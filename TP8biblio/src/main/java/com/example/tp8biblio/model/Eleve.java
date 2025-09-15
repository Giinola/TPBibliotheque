package com.example.tp8biblio.model;

public class Eleve {

    private int idEleve;

    private String nom;

    private String prenom;

    private String classe;

    public Eleve(int idEleve, String nom, String prenom, String classe) {
        this.idEleve = idEleve;
        this.nom = nom;
        this.prenom = prenom;
        this.classe = classe;
    }

    public Eleve() {

    }
// Getters/Setters

    public int getIdEleve() {
        return idEleve;
    }

    public void setIdEleve(int idEleve) {
        this.idEleve = idEleve;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }
}