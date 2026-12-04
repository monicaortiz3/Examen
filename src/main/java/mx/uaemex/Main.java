package mx.uaemex;

import mx.uaemex.etl.Cargador;
import mx.uaemex.etl.Extractor;
import mx.uaemex.etl.Transformador;
import mx.uaemex.modelo.Cliente;
import mx.uaemex.modelo.Producto;
import mx.uaemex.modelo.Venta;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // EXTRACCION
        Extractor extractor = new Extractor();
        List<Cliente> clientes = extractor.extraerClientes();
        List<Producto> productos = extractor.extraerProducto();
        List<Venta> ventas = extractor.extraerVenta();

        System.out.println("Total de clientes; " + clientes.size());
        System.out.println("Total de productos " + productos.size());
        System.out.println("Total de ventas: " + ventas.size());

        // 2. TRANSFORMACION
        Transformador transformador = new Transformador();
        List<String> errores = new ArrayList<>();

        //VALIDACION DE CLIENTE
        List<Cliente> clientesValidos = transformador.filtrarClientes(clientes, errores);
        System.out.println("\nCLIENTES VALIDOS");
        for (Cliente cliente : clientesValidos){
            System.out.println(cliente.getIdCliente() + " | " + cliente.getNombre());
        }

        //VALIDACION DE PRODUCTOS
        List<Producto> productosValidos = transformador.filtrarProductos(productos,errores);
        System.out.println("\nPRODUCTOS VALIDOS");
        for (Producto producto : productosValidos){
            System.out.println(producto.getIdProducto() + " | " + producto.getNombre() + " | "
            + producto.getPrecio());
        }
        //VALIDACION VENTAS
        List<Venta> ventasValidas = transformador.filtrarVentas(ventas,clientesValidos,productosValidos,errores);
        System.out.println("\nPRODUCTOS VALIDOS");
        for (Venta venta : ventasValidas){
            System.out.println("Venta: " + venta.getIdVenta() + " | Cliente: " + venta.getIdCliente()
            + " | Producto: " + venta.getIdProducto() + " | Cantidad: " + venta.getCantidad());
        }
        // MOSTRAR REGISTROS INVALIDOS
        System.out.println("\nREGISTROS INVALIDOS");
        for (String error : errores){
            System.out.println(error);
        }
        //RESUMEN
        System.out.println("\nClientes validos: "
                + clientesValidos.size());

        System.out.println("Clientes invalidos: "
                + (clientes.size() - clientesValidos.size()));

        System.out.println("Productos validos: "
                + productosValidos.size());

        System.out.println("Productos invalidos: "
                + (productos.size() - productosValidos.size()));

        System.out.println("Ventas validas: "
                + ventasValidas.size());

        System.out.println("Total de errores: "
                + errores.size());



        Cargador cargador = new Cargador();
        cargador.cargarCuarentena(errores);

    }

}