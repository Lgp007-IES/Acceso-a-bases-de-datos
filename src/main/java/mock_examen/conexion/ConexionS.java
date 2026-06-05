package mock_examen.conexion;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionS {
    final String URL = "jdbc:sqlite:db/vuelos.db";
    private static Connection conexion;
    public ConexionS() {
        try {
            conexion = DriverManager.getConnection(URL);
            System.out.println("Conectando a la BD");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static Connection getInstance(){
        try {
            if (conexion == null || conexion.isClosed())
                new ConexionS();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return conexion;
    }

    public static void main(String[] args) {
        System.out.println(ConexionS.getInstance());
        System.out.println(ConexionS.getInstance());
    }
}
