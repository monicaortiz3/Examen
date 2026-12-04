package mx.uaemex.dimension;

public class DimCliente {
    private Long claveCliente;
    private Long origen;
    private String nombre;

    public DimCliente(){
    }

    public DimCliente(Long claveCliente, Long origen, String nombre) {
        this.claveCliente = claveCliente;
        this.origen = origen;
        this.nombre = nombre;
    }

    public Long getClaveCliente() {
        return claveCliente;
    }

    public void setClaveCliente(Long claveCliente) {
        this.claveCliente = claveCliente;
    }

    public Long getOrigen() {
        return origen;
    }

    public void setOrigen(Long origen) {
        this.origen = origen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
