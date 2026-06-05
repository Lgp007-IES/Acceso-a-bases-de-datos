package mock_examen.modelo;


public class Vuelo {
    private final String numeroVuelo;
    private String aeropuertoSalida;
    private String ciudadDestino;
    private String aerolinea;
    private float duracionVuelo;

    public Vuelo(String numeroVuelo, String aeropuertoSalida, String ciudadDestino, String aerolinea, float duracionVuelo) {
        this.numeroVuelo = numeroVuelo;
        this.aeropuertoSalida = aeropuertoSalida;
        this.ciudadDestino = ciudadDestino;
        this.aerolinea = aerolinea;
        this.duracionVuelo = duracionVuelo;
    }

    public String getNumeroVuelo() {
        return numeroVuelo;
    }
    /*public void setNumeroVuelo(String numeroVuelo) {
        this.numeroVuelo = numeroVuelo;
    }*/
    public String getAeropuertoSalida() {
        return aeropuertoSalida;
    }
    public void setAeropuertoSalida(String aeropuertoSalida) {
        this.aeropuertoSalida = aeropuertoSalida;
    }
    public String getCiudadDestino() {
        return ciudadDestino;
    }
    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }
    public String getAerolinea() {
        return aerolinea;
    }
    public void setAerolinea(String aerolinea) {
        this.aerolinea = aerolinea;
    }
    public float getDuracionVuelo() {
        return duracionVuelo;
    }
    public void setDuracionVuelo(int duracionVuelo) {
        this.duracionVuelo = duracionVuelo;
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s, %s, %.2f",numeroVuelo,aeropuertoSalida,ciudadDestino,aerolinea,duracionVuelo);
    }
}
