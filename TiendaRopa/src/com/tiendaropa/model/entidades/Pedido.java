package com.tiendaropa.model.entidades;

import java.util.List;
import com.tiendaropa.model.patrones.component.Component;


public class Pedido {
    private final List<Component> productos;
    private final String usuario;
    private final int total;

    public Pedido(List<Component> productos, String usuario, int total) {
        this.productos = productos;
        this.usuario = usuario;
        this.total = total;
    }

    public List<Component> getProductos() {
        return productos;
    }

    public String getUsuario() {
        return usuario;
    }

    public int getTotal() {
        return total;
    }
}
