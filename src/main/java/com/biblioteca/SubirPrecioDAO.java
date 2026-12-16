
package com.biblioteca;

import java.util.Scanner;

// Práctica 3: buscar un producto, subirle el precio un 10 % y guardarlo
public class SubirPrecioDAO {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Número del producto: ");
        int id = sc.nextInt();

        ProductoDAO dao = new ProductoDAO();

        // 1. Buscamos el producto en MySQL
        Producto p = dao.buscarPorId(id);

        if (p == null) {

            System.out.println("[!] No existe ningún producto con el número " + id + ".");

        } else {

            // 2. Guardamos el precio original
            System.out.println("Antes: " + p);

            double precioAntes = p.getPrecio();

            // 3. Calculamos el incremento del 10 %
            p.setPrecio(precioAntes * 1.10);

            // 4. Actualizamos el producto en MySQL
            if (dao.actualizar(p)) {

                // 5. Recuperamos el producto actualizado
                Producto despues = dao.buscarPorId(id);

                System.out.println("Después: " + despues);

                System.out.println("Ha cambiado "
                        + String.format("%.2f", despues.getPrecio() - precioAntes)
                        + " € (de "
                        + String.format("%.2f", precioAntes)
                        + " € a "
                        + String.format("%.2f", despues.getPrecio())
                        + " €)");

            } else {

                System.out.println("[X] No se ha podido guardar el cambio.");

            }
        }

        sc.close();
    }
}
