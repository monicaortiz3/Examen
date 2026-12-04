package mx.uaemex.etl;

import mx.uaemex.dimension.DimCliente;
import mx.uaemex.dimension.DimProducto;
import mx.uaemex.modelo.Cliente;
import mx.uaemex.modelo.Producto;
import mx.uaemex.modelo.Venta;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Transformador {

    public String validarCliente(Cliente cliente) {
        if (cliente.getIdCliente() == null) {
            return "El id del cliente es nulo";
        }
        if (cliente.getNombre() == null || cliente.getNombre().isBlank()) {
            return "El nombre del cliente es obligatorio";
        }
        return null;
    }

    public List<Cliente> filtrarClientes(List<Cliente> clientes, List<String> errores) {

        List<Cliente> clientesValidos = new ArrayList<>();
        for (Cliente cliente : clientes) {
            String error = validarCliente(cliente);
            if (error == null) {
                clientesValidos.add(cliente);
            } else {
                errores.add("Cliente "
                        + cliente.getIdCliente()
                        + " - " + error);
            }
        }

        return clientesValidos;
    }

    public List<DimCliente> transformarDimCliente(List<Cliente> clientesValidos) {
        List<DimCliente> dimensionClientes = new ArrayList<>();
        long clave = 1;

        for (Cliente cliente : clientesValidos) {
            DimCliente dimCliente = new DimCliente(clave, cliente.getIdCliente(), cliente.getNombre());
            dimensionClientes.add(dimCliente);
            clave++;
        }
        ;
        return dimensionClientes;

    }


    public String validarProducto(Producto producto) {
        if (producto.getIdProducto() == null) {
            return "El id del producto es nulo";
        }
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            return "El nombre del producto es obligatorio";
        }
        if (producto.getPrecio() == null) {
            return "El precio del producto es nulo";
        }
        if (producto.getPrecio() <= 0) {
            return "El precio debe ser mayor que cero";
        }
        return null;
    }

    public List<Producto> filtrarProductos(List<Producto> productos, List<String> errores) {

        List<Producto> productosValidos = new ArrayList<>();
        for (Producto producto : productos) {
            String error = validarProducto(producto);
            if (error == null) {
                productosValidos.add(producto);
            } else {
                errores.add("Productos " + producto.getIdProducto() + " - " + error);
            }
        }
        return productosValidos;
    }

    public List<DimProducto> transformarDimProductos(List<Producto> productosValidos) {
        List<DimProducto> dimensionProductos = new ArrayList<>();

        long clave = 1;
        for (Producto producto : productosValidos) {
            DimProducto dimProducto = new DimProducto(clave, producto.getIdProducto(), producto.getNombre(), producto.getPrecio());
            dimensionProductos.add(dimProducto);
            clave++;
        }
        ;
        return dimensionProductos;
    }

    public String validarVenta(Venta venta) {
        if (venta.getIdVenta() == null) {
            return "El ID de la venta es nulo";
        }
        if (venta.getIdCliente() == null) {
            return "El ID cliente es nulo";
        }
        if (venta.getIdProducto() == null) {
            return "El ID del producto es nulo";
        }
        if (venta.getCantidad() == null) {
            return "La cantidad es nula";
        }
        if (venta.getCantidad() <= 0) {
            return "La cantidad debe ser mayor a cero";
        }
        return null;
    }

    public List<Venta> filtrarVentas(List<Venta> ventas, List<Cliente> clientesValidos, List<Producto> productosValidos, List<String> errores) {
        List<Venta> ventasValidas = new ArrayList<>();

        Set<Long> idsClientes = new HashSet<>();
        Set<Long> idsProductos = new HashSet<>();

        for (Cliente cliente : clientesValidos) {
            idsClientes.add(cliente.getIdCliente());
        }
        for (Producto producto : productosValidos) {
            idsProductos.add(producto.getIdProducto());
        }
        for (Venta venta : ventas) {
            String error = validarVenta(venta);
            if (error == null &&
                    !idsClientes.contains(venta.getIdCliente())) {
                error = "El cliente no existe o es inválido";
            }

            if (error == null &&
                    !idsProductos.contains(venta.getIdProducto())) {
                error = "El producto no existe o es inválido";
            }

            if (error == null) {
                ventasValidas.add(venta);
            } else {
                errores.add("Venta " + venta.getIdVenta() + " - " + error);
            }
        }

        return ventasValidas;
    }
}
