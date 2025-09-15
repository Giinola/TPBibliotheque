package com.example.tp8biblio.DAO;

import com.example.tp8biblio.model.Eleve;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;


public class EleveDAO {

    Connection conn;



    public EleveDAO(Connection connection) {
        this.conn = connection;
    }




    public void create(Eleve e) throws SQLException {

        String sql = "INSERT INTO eleve (nom, prenom, classe) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getNom());

            stmt.setString(2, e.getPrenom());

            stmt.setString(3, e.getClasse());

            stmt.executeUpdate();

        }

    }



    public List<Eleve> readAll() throws SQLException {

        List<Eleve> list = new ArrayList<>();

        String sql = "SELECT * FROM eleve";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Eleve e = new Eleve();

                e.setIdEleve(rs.getInt("id_eleve"));

                e.setNom(rs.getString("nom"));

                e.setPrenom(rs.getString("prenom"));

                e.setClasse(rs.getString("classe"));

                list.add(e);

            }

        }

        return list;

    }



    public void update(Eleve e) throws SQLException {

        String sql = "UPDATE eleve SET nom = ?, prenom = ?, classe = ? WHERE id_eleve = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getNom());

            stmt.setString(2, e.getPrenom());

            stmt.setString(3, e.getClasse());

            stmt.setInt(4, e.getIdEleve());

            stmt.executeUpdate();

        }

    }



    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM eleve WHERE id_eleve = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        }

    }

} 