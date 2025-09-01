package com.tiendaropa.view;
import com.tiendaropa.model.patrones.component.Producto;
import java.util.Map;

public class TiendaView {
    public void mostrarCatalogo(Map<Integer, Producto> catalogo) {
        try {
            System.out.println("---Catalogo de productos:---");
            for (Map.Entry<Integer, Producto> entry : catalogo.entrySet()) {
                Producto producto = entry.getValue();
                System.out.println(entry.getKey() + ". " + producto.getNombre() +
                        " - $" + Math.round(producto.getPrecio()) +
                        " (" + producto.getCategoria() + ")");
            }
            System.out.println("0. Salir | 5. Finalizar compra");
            System.out.println("----------------------------");
        } catch (Exception e) {
            mostrarError("Error al mostrar el catálogo: " + e.getMessage());
        }
    }

    public void mostrarProductoAgregado(String nombre) {
        System.out.println(nombre + " añadido al carrito.");
    }

    public void mostrarError(String mensaje) {
        System.out.println("[Error] " + mensaje);
    }
}

