package com.example.tp8biblio.DAO;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://postgresql-ginola.alwaysdata.net:5432/ginola_biblio";
        String user = "ginola";
        String password = "alwaysginola1";
        return DriverManager.getConnection(url, user, password);
    }

}