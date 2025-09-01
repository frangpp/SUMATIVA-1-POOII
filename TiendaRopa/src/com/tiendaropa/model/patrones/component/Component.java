/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaropa.model.patrones.component;

/**
 *
 * @author franciscagoeppinger
 */
public interface Component {
    double getPrecio();
    String getNombre();

    default Component getBaseComponent() {
        return this;
    }
}
