package com.biblioteca;

import java.util.ArrayList;

// Práctica 1: probar los dos métodos de LECTURA del DAO
public class PruebaListarDAO {
    public static void main(String[] args) {
        // Creamos el DAO (el encargado del almacén)
        ProductoDAO dao = new ProductoDAO();
        // 1) Todos los productos
        ArrayList<Producto> catalogo = dao.listarTodos();
        System.out.println("=== CATÁLOGO (" + catalogo.size()
                + " productos) ===");
        for (Producto p : catalogo) {
            System.out.println(p);
        }
        // 2) Uno que existe
        Producto monitor = dao.buscarPorId(3);
        if (monitor != null) {
            System.out.println("Producto 3: " + monitor.getNombre());
        }
        // 3) Uno que NO existe: el DAO devuelve null
        Producto noExiste = dao.buscarPorId(99);
        if (noExiste == null) {
            System.out.println("[!] El producto 99 no existe.");
        }
    }
}
