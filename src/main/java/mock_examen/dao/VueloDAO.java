package mock_examen.dao;

import mock_examen.modelo.Vuelo;

import java.util.List;
import java.util.Optional;

public interface VueloDAO {
    List<Vuelo> getAllVuelos();
    Optional<Vuelo> getVueloByNumeroVuelo (String numeroVuelo);
    void insertarVuelo(Vuelo Vuelo);
    void actualizarDuracionVuelo(String numeroVuelo, int nuevaDuracion);
}


