package com.pruebajava.persistencia;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionDB {
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=JavaWebPruebaDB;encrypt=true;trustServerCertificate=true";

    private static final String USER = "rocket";
    private static final String PASSWORD = "Holaholahola3!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
