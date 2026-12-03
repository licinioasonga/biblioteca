package com.biblioteca;

// La conexión abierta con MySQL
import java.sql.Connection;
// El que abre la conexión
import java.sql.DriverManager;
// La sentencia SQL con huecos ?
import java.sql.PreparedStatement;
// El error que da JDBC si algo falla
import java.sql.SQLException;
// Para leer lo que se escribe por teclado
import java.util.Scanner;
public class ActualizarLibro {
 public static void main(String[] args) {
 // Los datos para llegar a MySQL
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 // Cambia 1234 por TU contraseña
 String password = "1234";
 // Pedimos por teclado qué libro se ha prestado
 Scanner sc = new Scanner(System.in);
 System.out.print("ID del libro que se ha prestado: ");
 int idLibro = sc.nextInt();
 // Dos huecos: 1º ? = el nuevo valor de disponible | 2º ? = qué libro
 // cambiamos
 String sql = "UPDATE libro SET disponible = ? WHERE id_libro = ?";
 // PASO 1 (CONECTAR) y PASO 2 (PREPARAR)
 try (Connection conexion = DriverManager.getConnection(url, usuario,
 password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 // Casilla 1: false = ya no está disponible
 ps.setBoolean(1, false);
 // Casilla 2: el número que ha escrito el usuario
 ps.setInt(2, idLibro);
 // PASO 3 (EJECUTAR): executeUpdate() devuelve cuántas filas ha
 // cambiado
 int filas = ps.executeUpdate();
 // Si devuelve 0, el WHERE no ha encontrado ese libro.
 // ¡Ojo! MySQL NO da error en ese caso: lo comprobamos nosotros con un
 // if
 if (filas == 0) {
 System.out.println("[!] El libro " + idLibro
 + " no existe. Filas actualizadas: 0");
 } else {
 System.out.println("[OK] Libro " + idLibro
 + " actualizado. Filas actualizadas: " + filas);
 }
 } catch (SQLException e) {
 // Solo llegamos aquí si hay un error de verdad (conexión, SQL mal
 // escrito...)
 System.out.println("[X] Error al actualizar: " + e.getMessage());
 }
 // PASO 5 (CERRAR): Java ya lo ha cerrado todo. Cerramos también el
 // Scanner
 sc.close();
 }
}
