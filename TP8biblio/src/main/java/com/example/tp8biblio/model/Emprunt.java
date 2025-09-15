package com.example.tp8biblio.model;

import java.sql.Date;

public class Emprunt {
    private int id;
    private int idEleve;
    private String codeISBN;
    private Date dateEmprunt;
    private Date dateRetour;

    public Emprunt() {}

    public Emprunt(int id, int idEleve, String codeISBN, Date dateEmprunt, Date dateRetour) {
        this.id = id;
        this.idEleve = idEleve;
        this.codeISBN = codeISBN;
        this.dateEmprunt = dateEmprunt;
        this.dateRetour = dateRetour;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getIdEleve() {
        return idEleve;
    }

    public String getCodeISBN() {
        return codeISBN;
    }

    public Date getDateEmprunt() {
        return dateEmprunt;
    }

    public Date getDateRetour() {
        return dateRetour;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setIdEleve(int idEleve) {
        this.idEleve = idEleve;
    }

    public void setCodeISBN(String codeISBN) {
        this.codeISBN = codeISBN;
    }

    public void setDateEmprunt(Date dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public void setDateRetour(Date dateRetour) {
        this.dateRetour = dateRetour;
    }
}
