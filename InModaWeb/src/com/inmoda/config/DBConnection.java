package com.inmoda.config;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Clase para gestionar la conexión a la base de datos.
 * H2 o MySQL 
 */
public class DBConnection {
    private static final String URL = "jdbc:h2:~/inmodaDB";
    private static final String USER = "sa";
    private static final String PASS = "";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("org.h2.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión establecida con éxito");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}

