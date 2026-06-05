package mock_examen.dao;

import mock_examen.conexion.ConexionS;
import mock_examen.modelo.Vuelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VueloDAOImplem implements VueloDAO{
    private Connection conn = ConexionS.getInstance();


    @Override
    public List<Vuelo> getAllVuelos() {
        String sql = "SELECT * FROM vuelos;";
        List<Vuelo> vuelos = new ArrayList<>();
        try (Statement snt = conn.createStatement()) {
            ResultSet resultado = snt.executeQuery(sql);
            while (resultado.next()){
                Vuelo vuelo = new Vuelo(
                        resultado.getString(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getFloat(5)
                );
                vuelos.add(vuelo);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return vuelos;
    }

    @Override
    public Optional<Vuelo> getVueloByNumeroVuelo(String numeroDeVuelo) {
        String sql = "SELECT * FROM vuelos WHERE numeroVuelo LIKE ?;";
        Vuelo vuelo = null;
        try (PreparedStatement PrepStatement = conn.prepareStatement(sql)) {
            PrepStatement.setString(1,numeroDeVuelo);
            ResultSet resultado = PrepStatement.executeQuery();
            while (resultado.next()){
                vuelo = new Vuelo(
                        numeroDeVuelo,
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getFloat(5)
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.of(vuelo);
    }

    @Override
    public void insertarVuelo(Vuelo vuelo) {
        String sql = "INSERT INTO vuelos(numeroVuelo,aeropuertoSalida,ciudadDestino,aerolinea,duracionVuelo) VALUES (?,?,?,?,?);";
        try (PreparedStatement PrepStatement = conn.prepareStatement(sql)) {
            PrepStatement.setString(1, vuelo.getNumeroVuelo());
            PrepStatement.setString(2, vuelo.getAeropuertoSalida());
            PrepStatement.setString(3, vuelo.getCiudadDestino());
            PrepStatement.setString(4, vuelo.getAerolinea());
            PrepStatement.setFloat(5, vuelo.getDuracionVuelo());
            PrepStatement.executeUpdate();
            System.out.println("Vuelo Insertado");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void actualizarDuracionVuelo(String numeroVuelo, int nuevaDuracion) {
        String sql = "UPDATE vuelos SET duracionVuelo = ? WHERE numeroVuelo LIKE ?;";
        try (PreparedStatement PrepStatement = conn.prepareStatement(sql)) {
            PrepStatement.setFloat(1, nuevaDuracion);
            PrepStatement.setString(2,numeroVuelo);
            PrepStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
