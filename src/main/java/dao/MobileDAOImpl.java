package dao;

import conexion.ConexionSingleton;
import modelo.Mobile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MobileDAOImpl implements MobileDAO{
    private Connection conexion= ConexionSingleton.getInstance();
    @Override
    public void insertarMovil(Mobile mobile) {
        String sql = "insert into mobiles (brand, model, os, release, price) values (?, ?, ?, ?, ?);";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            //Preparamos la sentencia
            sentencia.setString(1,mobile.getMarca());
            sentencia.setString(2,mobile.getModelo());
            sentencia.setString(3,mobile.getSo());
            sentencia.setInt(4,mobile.getAnnoLanzamiento());
            sentencia.setDouble(5,mobile.getPrecio());
            //ejecutamos sentencia
            sentencia.executeUpdate();
            System.out.println("Insertado nuevo movil");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Mobile> obtenerTodosMoviles() {
        List<Mobile> mobiles = new ArrayList<>();
        String sql = "select * from mobiles;";
        try (Statement sentencia = conexion.createStatement()){
            ResultSet resultados = sentencia.executeQuery(sql);
            while (resultados.next()){
                int id = resultados.getInt(1);
                String marca = resultados.getString("brand");//Usando el nombre de la columna
                String modelo = resultados.getString("model");
                String os = resultados.getString(4);
                int anno = resultados.getInt(5);
                double precio = resultados.getDouble(6);
                Mobile mobile = new Mobile(id,marca,modelo,os,anno,precio);
                mobiles.add(mobile);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return mobiles;
    }

    @Override
    public List<Mobile> obtenerTodosMovilesPorMarca(String Marca) {
        return List.of();
    }

    @Override
    public Mobile obtenerMovilesPorID(int id) {
        return null;
    }

    @Override
    public boolean eliminarMovil(int id) {
        return false;
    }

    @Override
    public void actualizacionMoviil(Mobile mobile) {

    }

    public static void main(String[] args) {
        MobileDAO mobileDAO = new MobileDAOImpl();
        /*Mobile mobileNew = new Mobile("marca nueva", "moelo nuevo", "android", 2026, 100);
        mobileDAO.insertarMovil(mobileNew);*/
        int numeroMoviles = mobileDAO.obtenerTodosMoviles().size();
        System.out.printf("Nº de moviles en stock %d%n", numeroMoviles);
    }
}
