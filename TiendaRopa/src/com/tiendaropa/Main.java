/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa;

import com.tiendaropa.model.entidades.Tienda;
import com.tiendaropa.controller.TiendaController;
import com.tiendaropa.view.TiendaView;
import com.tiendaropa.view.CarritoView;
import com.tiendaropa.view.DescuentosView;

/**
 *
 * @author franciscagoeppinger
 */
public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda();

        // instancia las vistas para mostrar información al usuario
        TiendaView tiendaView = new TiendaView();
        CarritoView carritoView = new CarritoView();
        DescuentosView descuentosView = new DescuentosView();

        // forma el controlador principal, inyectando modelo y vistas
        TiendaController controller = new TiendaController(tienda, tiendaView, carritoView, descuentosView);
        controller.iniciarCompra();
    }
}

