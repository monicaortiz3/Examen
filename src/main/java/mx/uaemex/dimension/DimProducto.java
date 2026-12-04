package mx.uaemex.dimension;

public class DimProducto {
    private Long claveProducto;
    private Long idOrigen;
    private String nombre;
    private Double precio;

    public DimProducto() {
    }

    public DimProducto(Long claveProducto, Long idOrigen, String nombre, Double precio) {
        this.claveProducto = claveProducto;
        this.idOrigen = idOrigen;
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getClaveProducto() {
        return claveProducto;
    }

    public void setClaveProducto(Long claveProducto) {
        this.claveProducto = claveProducto;
    }

    public Long getIdOrigen() {
        return idOrigen;
    }

    public void setIdOrigen(Long idOrigen) {
        this.idOrigen = idOrigen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
