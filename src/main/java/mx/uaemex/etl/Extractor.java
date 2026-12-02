package mx.uaemex.etl;

import mx.uaemex.modelo.Cliente;
import mx.uaemex.modelo.Producto;
import mx.uaemex.modelo.Venta;

import java.util.ArrayList;
import java.util.List;

public class Extractor {

    public List<Cliente> extraerClientes(){
        List<Cliente> clientes = new ArrayList<>();

        clientes.add(new Cliente(101L, "Ana"));
        clientes.add(new Cliente(102L, "Carlos"));
        clientes.add(new Cliente(103L, "Maria"));
        clientes.add(new Cliente(104L, ""));
        clientes.add(new Cliente(105L, null));
        clientes.add(new Cliente(106L, "Laura"));

        return clientes;
    }
    public List<Producto> extraerProducto(){
        List<Producto> productos = new ArrayList<>();

        productos.add(new Producto(201L, "Laptop", 15000.0));
        productos.add(new Producto(202L, "Mouse", 250.0));
        productos.add(new Producto(203L, "Teclado", 500.0));
        productos.add(new Producto(204L, "Monitor", 3000.0));
        productos.add(new Producto(205L, "Impresora", null));
        productos.add(new Producto(206L, "", 800.0));

        return productos;
    }
    public List<Venta> extraerVenta(){
        List<Venta> ventas = new ArrayList<>();

        ventas.add(new Venta(301L, 101L, 201L, 2));
        ventas.add(new Venta(302L, 102L, 202L, 3));
        ventas.add(new Venta(303L, 103L, 203L, 4));
        ventas.add(new Venta(304L, 106L, 204L, 1));
        ventas.add(new Venta(305L, 104L, 202L, 2));
        ventas.add(new Venta(306L, 101L, 201L, null));

        return ventas;
    }
}
