package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSingleton {
    final String URL = "jdbc:sqlite:db/mobiles.db";
    private static Connection conexion;
    private ConexionSingleton(){
        try {
            conexion = DriverManager.getConnection(URL);
            System.out.println("Conectando a la BD...");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static Connection getInstance(){
        try {
            if (conexion == null || conexion.isClosed())
                new ConexionSingleton();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return conexion;
    }

    public static void main(String[] args) {
        System.out.println(ConexionSingleton.getInstance());
        System.out.println(ConexionSingleton.getInstance());
    }
}
