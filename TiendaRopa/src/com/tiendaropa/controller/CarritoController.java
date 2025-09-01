package com.tiendaropa.controller;

import com.tiendaropa.model.entidades.Carrito;
import com.tiendaropa.view.CarritoView;

public class CarritoController {
    private Carrito carrito;
    private CarritoView vista;


    public CarritoController(Carrito carrito, CarritoView vista) {
        this.carrito = carrito;
        this.vista = vista;
    }

    public void mostrarCarrito() {
        vista.mostrarCarrito(carrito.getProductos());
    }
}
