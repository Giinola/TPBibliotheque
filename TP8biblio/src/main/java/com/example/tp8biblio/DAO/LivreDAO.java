package com.example.tp8biblio.DAO;

import com.example.tp8biblio.model.Livre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDAO {

    Connection conn;

    public LivreDAO(Connection connection) {
        this.conn = connection;
    }

    public void create(Livre e) throws SQLException {

        String sql = "INSERT INTO livre (code_isbn,titre, auteur, annee_publication) VALUES (?, ?, ?,?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getCodeISBN());

            stmt.setString(2, e.getTitre());

            stmt.setString(3, e.getAuteur());

            stmt.setInt(4, e.getAnneePublication());

            stmt.executeUpdate();
        }
    }

    public List<Livre> readAll() throws SQLException {

        List<Livre> list = new ArrayList<>();

        String sql = "SELECT * FROM livre";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Livre e = new Livre();

                e.setCodeISBN(rs.getString("code_ISBN"));

                e.setTitre(rs.getString("titre"));

                e.setAuteur(rs.getString("auteur"));

                e.setAnneePublication(rs.getInt("annee_publication"));

                list.add(e);
            }
        }

        return list;
    }

    public void update(Livre e) throws SQLException {

        String sql = "UPDATE livre SET titre = ?, auteur = ?, annee_publication = ? WHERE code_isbn = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getTitre());

            stmt.setString(2, e.getAuteur());

            stmt.setInt(3, e.getAnneePublication());

            stmt.setString(4, e.getCodeISBN());

            stmt.executeUpdate();
        }
    }

    public void delete(String id) throws SQLException {

        String sql = "DELETE FROM livre WHERE code_isbn = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);

            stmt.executeUpdate();
        }
    }
}
