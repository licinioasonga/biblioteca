package com.biblioteca;

import java.sql.Connection;
// El que abre la conexión
import java.sql.DriverManager;
// La sentencia SQL con huecos ?
import java.sql.PreparedStatement;
// Las filas que nos devuelve un SELECT
import java.sql.ResultSet;
// El error que da JDBC si algo falla
import java.sql.SQLException;
// Para leer lo que se escribe por teclado (Día 2)
import java.util.Scanner;
public class BuscarLibroPorId {
 public static void main(String[] args) {
 // Los datos para llegar a MySQL
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 // Cambia 1234 por TU contraseña
 String password = "1234";
 // Pedimos por teclado el número del libro
 Scanner sc = new Scanner(System.in);
 System.out.print("Escribe el ID del libro que buscas: ");
 // nextInt() lee un número entero
 int idBuscado = sc.nextInt();
 // Un solo hueco ?: ahí irá el número que ha escrito el usuario
 String sql = "SELECT titulo, autor FROM libro WHERE id_libro = ?";
 // PASO 1 (CONECTAR) y PASO 2 (PREPARAR)
 try (Connection conexion = DriverManager.getConnection(url, usuario,
    password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 // ¡El orden importa! PRIMERO rellenamos el ?...
 ps.setInt(1, idBuscado);
 // ...y DESPUÉS ejecutamos (PASO 3)
 ResultSet rs = ps.executeQuery();
 // PASO 4 (LEER): buscamos por la clave primaria, así que llega 1 fila
 // o ninguna.
 // Por eso basta un if en lugar de un while
 if (rs.next()) {
 // rs.next() ha dado true: hay una fila, la leemos
 System.out.println("[OK] Título: " + rs.getString("titulo"));
 System.out.println("Autor: " + rs.getString("autor"));
 } else {
 // rs.next() ha dado false: MySQL no ha encontrado ningún libro
 // con ese id
 System.out.println("[!] No hay ningún libro con el ID "
 + idBuscado);
 }
 } catch (SQLException e) {
 System.out.println("[X] Error al buscar: " + e.getMessage());
 }
 // PASO 5 (CERRAR): Java ya lo ha cerrado todo. Cerramos también el
 // Scanner
 sc.close();
 }
}

