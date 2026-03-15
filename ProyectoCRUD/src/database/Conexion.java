package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:postgresql://localhost:5432/empresa";
    private static final String USER = "postgres";
    private static final String PASSWORD = "jeison12345";

    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa");
            return conn;
        } catch (SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
            return null;
        }
    }
}