package com.biblioteca;

import java.util.ArrayList;
// Para leer lo que se escribe por teclado
import java.util.Scanner;

// Práctica 4: usar el método nuevo del DAO
public class PruebaBuscarNombreDAO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Texto a buscar: ");
        String texto = sc.nextLine();
        ProductoDAO dao = new ProductoDAO();
        ArrayList<Producto> resultado = dao.buscarPorNombre(texto);
        // isEmpty() = «la lista está vacía»
        if (resultado.isEmpty()) {
            System.out.println("[!] Ningún producto contiene \"" + texto + "\".");
        } else {
            for (Producto p : resultado) {
                System.out.println(p);
            }
            System.out.println("Encontrados: " + resultado.size());
        }
        sc.close();
    }
}
