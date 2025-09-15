package com.example.tp8biblio.controller;

import com.example.tp8biblio.DAO.DBConnection;
import com.example.tp8biblio.DAO.EleveDAO;
import com.example.tp8biblio.model.Eleve;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class EleveController implements Initializable {

    private EleveDAO dao;
    private ObservableList<Eleve> data = FXCollections.observableArrayList();

    @FXML private TableView<Eleve> tableEleves;
    @FXML private TableColumn<Eleve, Integer> colId;
    @FXML private TableColumn<Eleve, String> colNom;
    @FXML private TableColumn<Eleve, String> colPrenom;
    @FXML private TableColumn<Eleve, String> colClasse;

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField classeField;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            Connection conn = new DBConnection().getConnection();
            dao = new EleveDAO(conn);

            colId.setCellValueFactory(new PropertyValueFactory<>("idEleve"));
            colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
            colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
            colClasse.setCellValueFactory(new PropertyValueFactory<>("classe"));

            refresh();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ajouterEleve(ActionEvent event) {
        try {
            Eleve e = new Eleve();
            e.setNom(nomField.getText());
            e.setPrenom(prenomField.getText());
            e.setClasse(classeField.getText());
            dao.create(e);
            refresh();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void supprimerEleve(ActionEvent event) {
        Eleve e = tableEleves.getSelectionModel().getSelectedItem();
        if (e != null) {
            try {
                dao.delete(e.getIdEleve());
                refresh();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void refresh() throws SQLException {
        List<Eleve> eleves = dao.readAll();
        data.setAll(eleves);
        tableEleves.setItems(data);
    }
}
