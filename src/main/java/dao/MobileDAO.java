package dao;

import modelo.Mobile;

import java.util.List;

public interface MobileDAO {
    void insertarMovil(Mobile mobile);
    List<Mobile> obtenerTodosMoviles();
    List<Mobile> obtenerTodosMovilesPorMarca(String Marca);
    Mobile obtenerMovilesPorID(int id);
    boolean eliminarMovil(int id);
    void actualizacionMoviil(Mobile mobile);

}
