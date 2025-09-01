/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.model.patrones.command;
import com.tiendaropa.model.patrones.component.Component;
import com.tiendaropa.model.patrones.decorator.DescuentoCategoria;

/**
 *
 * @author franciscagoeppinger
 */
public class AplicarDescuentoCategoria implements Command {
    private final Component producto;
    private final String categoria;
    private Component resultado;
    private final double porcentaje;

    public AplicarDescuentoCategoria(Component producto, String categoria, double porcentaje) {
        if (producto == null || categoria == null || porcentaje < 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        this.producto = producto;
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    @Override
    public void ejecutar() {
        resultado = new DescuentoCategoria(producto, categoria, porcentaje);
    }

    public Component getResultado() {
        return resultado;
    }

}

