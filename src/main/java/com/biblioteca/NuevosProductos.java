



package com.biblioteca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NuevosProductos {

    public static void main(String[] args) {

        System.out.println("=== NUEVOS PRODUCTOS ===");

        // Creamos los dos nuevos productos
        // Los ID se asignarán desde MySQL si usamos AUTO_INCREMENT.
        Producto webcam = new Producto(0, "Webcam", 49.90, 10);

        Producto alfombrilla = new Producto(0, "Alfombrilla", 9.90, 20);

        // Mostramos los productos creados
        System.out.println(webcam);
        System.out.println(alfombrilla);

        // a) Buscar la webcam en MySQL por su ID
        System.out.println("\n=== APARTADO A: BUSCAR WEBCAM ===");

        Producto webcamBD =
                MapeoProductosJDBC.buscarPorId(webcam.getIdProducto());

        if (webcamBD != null) {
            System.out.println("Webcam encontrada: " + webcamBD);
        } else {
            System.out.println("No se ha encontrado la webcam.");
        }

        // b) Calcular el valor de los nuevos productos
        System.out.println("\n=== APARTADO B: VALOR DE NUEVOS PRODUCTOS ===");

        double valorNuevos =
                webcam.getPrecio() * webcam.getStock()
                + alfombrilla.getPrecio() * alfombrilla.getStock();

        System.out.println("Valor de la webcam: "
                + webcam.getPrecio() * webcam.getStock() + " €");

        System.out.println("Valor de la alfombrilla: "
                + alfombrilla.getPrecio() * alfombrilla.getStock() + " €");

        System.out.println("Valor total de los nuevos productos: "
                + String.format("%.2f", valorNuevos) + " €");

        // c) Calcular el valor de toda la tienda
        System.out.println("\n=== APARTADO C: VALOR DE TODA LA TIENDA ===");

        double valorTienda = 0;

        for (Producto p : MapeoProductosJDBC.obtenerTodosLosProductos()) {

            valorTienda += p.getPrecio() * p.getStock();
        }

        System.out.println("Valor total de la tienda: "
                + String.format("%.2f", valorTienda) + " €");
    }
}
