package com.biblioteca;

import java.util.Scanner;

// Práctica 2: el main PREGUNTA al usuario; el DAO GUARDA
public class AltaProductoDAO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Primero el texto (nextLine) y después los números
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        // ¡Ojo! Los decimales se escriben con COMA: 79,90
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt();
        // Un objeto nuevo, sin número
        Producto nuevo = new Producto(nombre, precio, stock);
        // Se lo damos al DAO: él sabe cómo guardarlo
        ProductoDAO dao = new ProductoDAO();
        if (dao.insertar(nuevo)) {
            System.out.println("[OK] Guardado con el número "
                    + nuevo.getIdProducto() + ": " + nuevo);
        } else {
            System.out.println("[X] No se ha podido guardar.");
        }
        sc.close();
    }
}
