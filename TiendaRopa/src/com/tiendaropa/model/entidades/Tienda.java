/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.model.entidades;
import com.tiendaropa.model.servicios.DiscountManager;
import com.tiendaropa.model.patrones.component.Component;
import com.tiendaropa.model.patrones.component.Producto;
import com.tiendaropa.model.patrones.decorator.DescuentoCategoria;
import com.tiendaropa.model.patrones.decorator.DescuentoPorCantidad;

import java.util.*;
/**
 *
 * @author franciscagoeppinger
 */
public class Tienda {
    private final Map<Integer, Producto> catalogo = new LinkedHashMap<>();
    private final Carrito carrito = new Carrito();

    public Tienda() {
        catalogo.put(1, new Producto("Polera Algodon", 10000, "Camisetas"));
        catalogo.put(2, new Producto("Jeans Baggy", 15000, "Pantalones"));
        catalogo.put(3, new Producto("Chaqueta", 20000, "Abrigos"));
        catalogo.put(4, new Producto("Cardigan", 25000, "Abrigos"));
    }

    public Map<Integer, Producto> getCatalogo() {
        return catalogo;
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public void agregarAlCarrito(Component producto) {
        carrito.agregarProducto(producto);
    }

    public void limpiarCarrito() {
        carrito.limpiar();
    }
}

