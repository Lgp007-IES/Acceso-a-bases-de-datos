package modelo;

import java.util.Objects;

public class Mobile {
    private int id;
    private String marca;
    private String modelo;
    private String so;
    private int annoLanzamiento;
    private double precio;

    public Mobile(int id, String marca, String modelo, String so, int annoLanzamiento, double precio) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.so = so;
        this.annoLanzamiento = annoLanzamiento;
        this.precio = precio;
    }
    public Mobile(String marca, String modelo, String so, int annoLanzamiento, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.so = so;
        this.annoLanzamiento = annoLanzamiento;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getSo() {
        return so;
    }
    public void setSo(String so) {
        this.so = so;
    }
    public int getAnnoLanzamiento() {
        return annoLanzamiento;
    }
    public void setAnnoLanzamiento(int annoLanzamiento) {
        this.annoLanzamiento = annoLanzamiento;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Mobile mobile = (Mobile) o;
        return id == mobile.id;
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("%d,%s,%s,%s,%d,%.2f",id,marca,modelo,so,annoLanzamiento,precio);
    }
}
