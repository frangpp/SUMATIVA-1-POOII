package com.tiendaropa.view;

import java.util.List;
import com.tiendaropa.model.patrones.component.Component;

public class CarritoView {
    public void mostrarCarrito(List<Component> items) {
        System.out.println("-----Contenido del carrito:-----");
        if (items == null || items.isEmpty()) {
            System.out.println("El carrito está vacío.");
            return;
        }
        int i= 1;
        for (Component item : items) {
            System.out.printf("%d. %s - $%.0f\n", i++, item.getNombre(), item.getPrecio());
        }
        System.out.println("=============================");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("[Carrito] " + mensaje);
    }
}

