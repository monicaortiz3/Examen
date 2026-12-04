package mx.uaemex.hechos;

public class FactVenta {
    private Long claveCliente;
    private Long claveProducto;
    private Integer cantidad;
    private Double precioUnitario;
    private Double importe;

    public FactVenta() {
    }

    public FactVenta(Long claveCliente, Long claveProducto, Integer cantidad, Double precioUnitario, Double importe) {
        this.claveCliente = claveCliente;
        this.claveProducto = claveProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.importe = importe;
    }

    public Long getClaveCliente() {
        return claveCliente;
    }

    public void setClaveCliente(Long claveCliente) {
        this.claveCliente = claveCliente;
    }

    public Long getClaveProducto() {
        return claveProducto;
    }

    public void setClaveProducto(Long claveProducto) {
        this.claveProducto = claveProducto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }
}
