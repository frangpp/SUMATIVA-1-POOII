package com.tiendaropa.model.entidades;

import java.util.ArrayList;
import java.util.List;
import com.tiendaropa.model.patrones.component.Component;


public class Carrito {
    private final List<Component> productos = new ArrayList<>();

    public void agregarProducto(Component producto) {
        productos.add(producto);
    }

    public void limpiar() {
        productos.clear();
    }

    public List<Component> getProductos() {
        return productos;
    }

    public double calcularTotal() {
        return productos.stream().mapToDouble(Component::getPrecio).sum();
    }

}
