package com.example.tp8biblio.controller;

import com.example.tp8biblio.DAO.DBConnection;
import com.example.tp8biblio.DAO.LivreDAO;
import com.example.tp8biblio.model.Livre;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.List;

public class LivreController implements Initializable {

    private LivreDAO dao;

    private ObservableList<Livre> data = FXCollections.observableArrayList();

    @FXML
    private TableView<Livre> tableLivre;

    @FXML
    private TextField titreField;

    @FXML
    private TextField auteurField;

    @FXML
    private TextField anneeField;

    @FXML
    private TextField codeIsbnField;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            dao = new LivreDAO(new DBConnection().getConnection());
            refresh();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ajouterLivre(ActionEvent event) {
        try {
            Livre e = new Livre();
            e.setTitre(titreField.getText());
            e.setAuteur(auteurField.getText());
            e.setAnneePublication(Integer.parseInt(anneeField.getText()));
            e.setCodeISBN(codeIsbnField.getText());


            dao.create(e);
            refresh();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void supprimerLivre(ActionEvent event) {
        Livre e = tableLivre.getSelectionModel().getSelectedItem();
        if (e != null) {
            try {
                dao.delete(e.getCodeISBN());
                refresh();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void refresh() throws SQLException {
        List<Livre> livres = dao.readAll();
        data.setAll(livres);
        tableLivre.setItems(data);
    }
}
