package com.tiendaropa.controller;

import com.tiendaropa.model.entidades.Tienda;
import com.tiendaropa.model.patrones.component.Producto;
import com.tiendaropa.model.patrones.component.Component;
import com.tiendaropa.model.servicios.DiscountManager;
import com.tiendaropa.view.TiendaView;
import com.tiendaropa.view.CarritoView;
import com.tiendaropa.view.DescuentosView;

import java.util.Scanner;

public class TiendaController {
    private final Tienda tienda;
    private final TiendaView tiendaView;
    private final CarritoView carritoView;
    private final DescuentosView descuentosView;
    private final CarritoController carritoController;
    private final DescuentosController descuentosController; // Nuevo

    public TiendaController(Tienda tienda, TiendaView tiendaView, CarritoView carritoView, DescuentosView descuentosView) {
        this.tienda = tienda;
        this.tiendaView = tiendaView;
        this.carritoView = carritoView;
        this.descuentosView = descuentosView;
        this.carritoController = new CarritoController(tienda.getCarrito(), carritoView);
        this.descuentosController = new DescuentosController(descuentosView); // Nuevo
    }

    public void iniciarCompra() {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        while (true) {
            tiendaView.mostrarCatalogo(tienda.getCatalogo());
            System.out.print("Opción: ");
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
                continue;
            }

            if (opcion == 0) break;

            if (tienda.getCatalogo().containsKey(opcion)) {
                Component producto = tienda.getCatalogo().get(opcion);
                // Ahora delega la lógica de descuentos automáticos
                Component productoConDescuentos = descuentosController.aplicarDescuentosAutomaticos(
                        producto, tienda.getCarrito().getProductos().size()
                );
                tienda.agregarAlCarrito(productoConDescuentos);
                tiendaView.mostrarProductoAgregado(producto.getNombre());
            } else if (opcion == 5) {
                finalizarCompra(scanner);
                break;
            } else {
                System.out.println("Opción no válida, intenta de nuevo.");
            }
        }
        scanner.close();
    }

    private void finalizarCompra(Scanner scanner) {
        carritoController.mostrarCarrito();
        double totalOriginal = 0;
        double totalConDescuentos = 0;

        for (Component item : tienda.getCarrito().getProductos()) {
            if (item instanceof Producto) {
                Producto prod = (Producto) item;
                totalOriginal += prod.getPrecio();
            } else {
                totalOriginal += obtenerProductoBase(item).getPrecio();
            }
            totalConDescuentos += item.getPrecio();
        }

        System.out.println("Subtotal original: $" + Math.round(totalOriginal));
        System.out.println("Total con descuentos: $" + Math.round(totalConDescuentos));
        System.out.print("Si tienes un código de descuento, ingrésalo ahora (o presiona Enter para continuar): ");
        String codigoDescuento = scanner.nextLine().trim();

        double totalFinal = totalConDescuentos;
        if (!codigoDescuento.isEmpty()) {
            DiscountManager dm = DiscountManager.getInstance();
            double descuentoAdicional = dm.calculadoraDeDescuentos((int) totalConDescuentos, codigoDescuento);
            if (descuentoAdicional > 0) {
                descuentosView.mostrarMensajeDcto("Descuento adicional aplicado: $" + Math.round(descuentoAdicional));
                totalFinal = totalConDescuentos - descuentoAdicional;
            } else {
                descuentosView.mostarCodigoInvalido();
            }
        }
        System.out.println("Total de la compra: $" + Math.round(totalFinal));
        System.out.println("¡Gracias por tu compra!");
    }

    private Producto obtenerProductoBase(Component component) {
        if (component instanceof Producto) {
            return (Producto) component;
        }
        try {
            java.lang.reflect.Field field = component.getClass().getSuperclass().getDeclaredField("componente");
            field.setAccessible(true);
            Component base = (Component) field.get(component);
            return obtenerProductoBase(base);
        } catch (Exception e) {
            tiendaView.mostrarError("No se pudo obtener el producto base: " + e.getMessage());
            return null;
        }
    }
}

