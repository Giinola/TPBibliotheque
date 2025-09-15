package com.example.tp8biblio.model;

public class Livre {
    private String codeISBN;
    private String titre;
    private String auteur;
    private int anneePublication;

    public Livre() {
        // constructeur vide pour JavaFX ou DAO
    }

    public Livre(String codeISBN, String titre, String auteur, int anneePublication) {
        this.codeISBN = codeISBN;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
    }

    // --- Getter et Setter pour codeISBN ---
    public String getCodeISBN() {
        return codeISBN;
    }

    public void setCodeISBN(String codeISBN) {
        this.codeISBN = codeISBN;
    }

    // --- Autres Getters/Setters ---
    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }
}
