package mock_examen;

import mock_examen.dao.VueloDAO;
import mock_examen.dao.VueloDAOImplem;
import mock_examen.modelo.Vuelo;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        VueloDAO vueloDAO = new VueloDAOImplem();
        vueloDAO.getAllVuelos().forEach(System.out::println);
        System.out.println("--------------------");
        System.out.println("--------------------");
        Optional<Vuelo> OpVuelo = vueloDAO.getVueloByNumeroVuelo("WN2726");
        if (OpVuelo.isPresent())
            System.out.println(OpVuelo.get());
        else
            System.out.println("Vuelo no encontrado");

        System.out.println("--------------------");
        System.out.println("--------------------");

        Optional<Vuelo> OpVuelo3 = vueloDAO.getVueloByNumeroVuelo("asd");
        if (OpVuelo3.isPresent())
            System.out.println("Este vuelo ya existe");
        else {
            vueloDAO.insertarVuelo(new Vuelo("asd", "aeropuerto", "ciudad", "aerolinea", 3));
            System.out.println("Vuelo insertado");
        }
        System.out.println("--------------------");
        System.out.println("--------------------");
        vueloDAO.getAllVuelos().forEach(System.out::println);
        vueloDAO.actualizarDuracionVuelo("asd",8);
        System.out.println();
        System.out.println("Duracion actualizada!");
        Optional<Vuelo> OpVuelo2 = vueloDAO.getVueloByNumeroVuelo("asd");
        if (OpVuelo2.isPresent())
            System.out.println(OpVuelo2.get());
        else
            System.out.println("Vuelo no encontrado");
    }
}
