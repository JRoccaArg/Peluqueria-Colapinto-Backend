package com.pruebajava.persistencia;

import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {
        try (Connection conn = ConexionDB.getConnection()) {
            System.out.println("Conexión exitosa");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
