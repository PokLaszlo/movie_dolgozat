package com.example.Model;

import java.sql.Connection;
import java.sql.SQLException;

public class Sqlite implements Database {

    @Override
    public Connection connect() {
        try {
            return try_connect();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    private Connection try_connect() throws SQLException {
        System.out.println("Kapcsolódás az adatbázisba...");
        return java.sql.DriverManager.getConnection("jdbc:sqlite:database.sqlite");
    }
    
}
