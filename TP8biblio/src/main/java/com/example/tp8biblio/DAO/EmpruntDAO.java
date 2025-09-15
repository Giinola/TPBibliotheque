package com.example.tp8biblio.DAO;

import com.example.tp8biblio.model.Emprunt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {
    private Connection conn;

    public EmpruntDAO(Connection connection) {
        this.conn = connection;
    }

    public void create(Emprunt e) throws SQLException {
        String sql = "INSERT INTO emprunt (id_eleve, code_isbn, date_emprunt, date_retour) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, e.getIdEleve());
            stmt.setString(2, e.getCodeISBN());
            stmt.setDate(3, e.getDateEmprunt());
            stmt.setDate(4, e.getDateRetour());
            stmt.executeUpdate();
        }
    }

    public List<Emprunt> readAll() throws SQLException {
        List<Emprunt> list = new ArrayList<>();
        String sql = "SELECT * FROM emprunt";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Emprunt e = new Emprunt();
                e.setId(rs.getInt("id"));
                e.setIdEleve(rs.getInt("id_eleve"));
                e.setCodeISBN(rs.getString("code_isbn"));
                e.setDateEmprunt(rs.getDate("date_emprunt"));
                e.setDateRetour(rs.getDate("date_retour"));
                list.add(e);
            }
        }
        return list;
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM emprunt WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
