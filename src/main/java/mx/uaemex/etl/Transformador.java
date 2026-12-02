package mx.uaemex.etl;

import mx.uaemex.modelo.Cliente;
import mx.uaemex.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class Transformador {

    public String validarCliente(Cliente cliente){
        if (cliente.getIdCliente() == null){
            return "El id del cliente es nulo";
        }
        if (cliente.getNombre() == null || cliente.getNombre().isBlank()){
            return "El nombre del cliente es obligatorio";
        }
        return null;
    }
    public List<Cliente> filtrarClientes(List<Cliente> clientes, List<String> errores){

        List<Cliente> clientesValidos = new ArrayList<>();
        for (Cliente cliente: clientes){
            String error = validarCliente(cliente);
            if (error == null){
                clientesValidos.add(cliente);
            }else{
                errores.add("Cliente "
                        + cliente.getIdCliente()
                        + " - " + error);
            }
        }

        return clientesValidos;
            }

            public String validarProducto(Producto producto){
                if (producto.getIdProducto() == null){
                    return "El id del producto es nulo";
                }
                if (producto.getNombre() == null || producto.getNombre().isBlank()){
                    return "El nombre del producto es obligatorio";
                }
                if (producto.getPrecio() == null){
                    return "El precio del producto es nulo";
                }
                if (producto.getPrecio() <= 0){
                    return "El precio debe ser mayor que cero";
                }
                return null;
            }
            public List<Producto> filtrarProductos(List<Producto> productos, List<String> errores){

                List<Producto> productosValidos = new ArrayList<>();
                for (Producto producto : productos){
                    String error = validarProducto(producto);
                    if (error == null){
                        productosValidos.add(producto);
                    }else{
                        errores.add("Productos " + producto.getIdProducto() + " - " + error);
                    }
                }
                return productosValidos;
            }
        }
