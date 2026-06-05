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
            Mobile mobile = null;
            int id;
            String marca;
            while (resultados.next()){
                id = resultados.getInt(1);
                marca = resultados.getString("brand");//Usando el nombre de la columna
                String modelo = resultados.getString("model");
                String os = resultados.getString(4);
                int anno = resultados.getInt(5);
                double precio = resultados.getDouble(6);
                mobile = new Mobile(id,marca,modelo,os,anno,precio);
                mobiles.add(mobile);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return mobiles;
    }

    @Override
    public List<Mobile> obtenerTodosMovilesPorMarca(String marca) {
        List<Mobile> mobiles = new ArrayList<>();
        String sql = "select * from mobiles where brand like ?;";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)){
            sentencia.setString(1, "%" + marca + "%");
            ResultSet resultados = sentencia.executeQuery();
            Mobile mobile = null;
            int id;
            while (resultados.next()){
                id = resultados.getInt(1);
                marca = resultados.getString("brand");//Usando el nombre de la columna
                String modelo = resultados.getString("model");
                String os = resultados.getString(4);
                int anno = resultados.getInt(5);
                double precio = resultados.getDouble(6);
                mobile = new Mobile(id,marca,modelo,os,anno,precio);
                mobiles.add(mobile);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return mobiles;
    }

    @Override
    public Mobile obtenerMovilesPorID(int id) {
        String sql = "select * from mobiles where id = ?;";
        Mobile mobile = null;
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)){
            sentencia.setInt(1, id);
            ResultSet resultados = sentencia.executeQuery();
            String marca;
            while (resultados.next()){
                id = resultados.getInt(1);
                marca = resultados.getString("brand");//Usando el nombre de la columna
                String modelo = resultados.getString("model");
                String os = resultados.getString(4);
                int anno = resultados.getInt(5);
                double precio = resultados.getDouble(6);
                mobile = new Mobile(id,marca,modelo,os,anno,precio);

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return mobile;
    }

    @Override
    public boolean eliminarMovil(int id) {
        String sql = "delete from mobiles where id = ?;";
        int resultados;
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            resultados = sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        /*if (resultados>0)
            return true;
        else
            return false;*/
        return resultados != 0;
    }

    @Override
    public void actualizacionMoviil(Mobile mobile) {
        String sql = "UPDATE mobiles SET brand = ?, model = ?, os = ?, release = ?, price = ? where id = ?;";
        int resultados;
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, mobile.getMarca());
            sentencia.setString(2, mobile.getModelo());
            sentencia.setString(3, mobile.getSo());
            sentencia.setInt(4, mobile.getAnnoLanzamiento());
            sentencia.setDouble(5, mobile.getPrecio());
            sentencia.setInt(6, mobile.getId());
            sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

        public static void main(String[] args) {
        MobileDAO mobileDAO = new MobileDAOImpl();
        /*Mobile mobileNew = new Mobile("marca nueva", "moelo nuevo", "android", 2026, 100);
        mobileDAO.insertarMovil(mobileNew);*/
        mobileDAO.obtenerTodosMovilesPorMarca("Samsung").forEach(System.out::println);
        int numeroMoviles = mobileDAO.obtenerTodosMovilesPorMarca("Samsung").size();
        System.out.printf("Nº de moviles en stock %d%n", numeroMoviles);
        System.out.println();
        Mobile movil = mobileDAO.obtenerMovilesPorID(8);
        System.out.println(movil);

        System.out.println(mobileDAO.eliminarMovil(8)? "Se ha eliminado el dato solicitado":"No se ha eliminado ningun dato");
        System.out.println();

        mobileDAO.actualizacionMoviil(new Mobile(999,"marca","modelo","os",2026,3));
            System.out.println(mobileDAO.obtenerMovilesPorID(999));
    }
}
