package com.tiendaropa.controller;

import com.tiendaropa.view.DescuentosView;
import com.tiendaropa.model.patrones.component.Component;
import com.tiendaropa.model.patrones.component.Producto;
import com.tiendaropa.model.patrones.decorator.DescuentoCategoria;
import com.tiendaropa.model.patrones.decorator.DescuentoPorCantidad;
import java.util.List;
import com.tiendaropa.model.patrones.command.Command;

public class DescuentosController {
    private DescuentosView vista;

    public DescuentosController(DescuentosView vista) {
        this.vista = vista;
    }

    // Aplica una lista de comandos de descuento al producto
    public Component aplicarDescuentos(Component producto, List<Command> descuentos) {
        Component resultado = producto;
        for (Command cmd : descuentos) {
            cmd.ejecutar();
            try {
                resultado = (Component) cmd.getClass().getMethod("getResultado").invoke(cmd);
            } catch (Exception e) {
                vista.mostrarMensajeDcto("Error aplicando descuento: " + e.getMessage());
            }
        }
        return resultado;
    }

    // Nuevo: Aplica descuentos automáticos por cantidad y categoría
    public Component aplicarDescuentosAutomaticos(Component producto, int cantidadEnCarrito) {
        Component productoConDescuentos = producto;
        if (cantidadEnCarrito >= 2) {
            productoConDescuentos = new DescuentoPorCantidad(productoConDescuentos, 2, 5, cantidadEnCarrito + 1);
            vista.mostrarMensajeDcto("¡Descuento por cantidad aplicado! (5%)");
        }
        if (producto instanceof Producto) {
            Producto prod = (Producto) producto;
            if ("Abrigos".equals(prod.getCategoria())) {
                productoConDescuentos = new DescuentoCategoria(productoConDescuentos, "Abrigos", 10.0);
                vista.mostrarMensajeDcto("¡Descuento por categoría 'Abrigos' aplicado! (10%)");
            }
        }
        return productoConDescuentos;
    }

    public void mostrarMensajeDcto(String mensaje) {
        vista.mostrarMensajeDcto(mensaje);
    }
}
