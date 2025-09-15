package com.example.tp8biblio.controller;

import com.example.tp8biblio.DAO.DBConnection;
import com.example.tp8biblio.DAO.EmpruntDAO;
import com.example.tp8biblio.model.Emprunt;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.ActionEvent;

import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class EmpruntController implements Initializable {

    private EmpruntDAO dao;
    private ObservableList<Emprunt> data = FXCollections.observableArrayList();

    @FXML private TableView<Emprunt> tableEmprunts;
    @FXML private TableColumn<Emprunt, Integer> colId;
    @FXML private TableColumn<Emprunt, Integer> colIdEleve;
    @FXML private TableColumn<Emprunt, String> colIsbn;
    @FXML private TableColumn<Emprunt, Date> colDateEmprunt;
    @FXML private TableColumn<Emprunt, Date> colDateRetour;

    @FXML private TextField idEleveField;
    @FXML private TextField codeIsbnField;
    @FXML private TextField dateEmpruntField;
    @FXML private TextField dateRetourField;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            Connection conn = new DBConnection().getConnection();
            dao = new EmpruntDAO(conn);

            colId.setCellValueFactory(new PropertyValueFactory<>("id"));
            colIdEleve.setCellValueFactory(new PropertyValueFactory<>("idEleve"));
            colIsbn.setCellValueFactory(new PropertyValueFactory<>("codeISBN"));
            colDateEmprunt.setCellValueFactory(new PropertyValueFactory<>("dateEmprunt"));
            colDateRetour.setCellValueFactory(new PropertyValueFactory<>("dateRetour"));

            refresh();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ajouterEmprunt(ActionEvent event) {
        System.out.println("Clic sur le bouton Ajouter");

        try {
            Emprunt e = new Emprunt();
            e.setIdEleve(Integer.parseInt(idEleveField.getText()));
            e.setCodeISBN(codeIsbnField.getText());
            e.setDateEmprunt(Date.valueOf(dateEmpruntField.getText()));
            e.setDateRetour(Date.valueOf(dateRetourField.getText()));

            dao.create(e);
            refresh();

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText("Erreur lors de l'ajout");
            alert.setContentText("Vérifie les champs (ID élève valide, ISBN existant, date au format YYYY-MM-DD)");
            alert.showAndWait();
        }
    }

    @FXML
    private void supprimerEmprunt(ActionEvent event) {
        Emprunt e = tableEmprunts.getSelectionModel().getSelectedItem();
        if (e != null) {
            try {
                dao.delete(e.getId());
                refresh();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void refresh() {
        try {
            List<Emprunt> emprunts = dao.readAll();
            data.setAll(emprunts);
            tableEmprunts.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
