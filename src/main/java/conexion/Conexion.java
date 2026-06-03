package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    final String URL = "jdbc:sqlite:db/mobiles.db";
    private Connection conexion;
    public Conexion() {
        try {
            conexion = DriverManager.getConnection(URL);
            System.out.println("Conectando a la BD...");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public Connection getConexion(){
        return conexion;
    }

    public static void main(String[] args) {
        System.out.println(new Conexion().getConexion());
    }


}
