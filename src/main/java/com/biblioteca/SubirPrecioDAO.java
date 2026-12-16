package com.biblioteca;

// Para leer lo que se escribe por teclado
import java.util.Scanner;

// Práctica 3: buscar un producto, subirle el precio un 10 % y guardarlo
public class SubirPrecioDAO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número del producto: ");
        int id = sc.nextInt();
        ProductoDAO dao = new ProductoDAO();
        // 1. Pedimos el objeto al DAO
        Producto p = dao.buscarPorId(id);
        if (p == null) {
            System.out.println("[!] No existe ningún producto con el número " + id
                    + ".");
        } else {
            System.out.println("Antes: " + p);
            // 2. Lo cambiamos EN JAVA: precio × 1.10 = 10 % más
            p.setPrecio(p.getPrecio() * 1.10);
            // 3. Le pedimos al DAO que lo guarde en MySQL
            if (dao.actualizar(p)) {
                System.out.println("Después: " + dao.buscarPorId(id));
            }
        }
        sc.close();
    }
}
