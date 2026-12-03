package com.biblioteca;

// La conexión abierta con MySQL
import java.sql.Connection;
// El que abre la conexión
import java.sql.DriverManager;
// La sentencia SQL que enviamos a MySQL
import java.sql.PreparedStatement;
// Las filas que nos devuelve un SELECT
import java.sql.ResultSet;
// El error que da JDBC si algo falla
import java.sql.SQLException;
public class ListarLibros {
 public static void main(String[] args) {
 // Los datos para llegar a MySQL (los mismos en todos los programas de
 // hoy)
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 // Cambia 1234 por TU contraseña
 String password = "1234";
 // La consulta, escrita igual que en Workbench (pero sin el ; del final)
 String sql = "SELECT id_libro, titulo, autor FROM libro";
 // PASO 1 (CONECTAR) y PASO 2 (PREPARAR): los dos dentro de los paréntesis
 // del try,
 // separados por punto y coma. Java cerrará los dos él solo al terminar
 try (Connection conexion = DriverManager.getConnection(url, usuario,
 password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 // PASO 3 (EJECUTAR): executeQuery() es SOLO para SELECT.
 // MySQL nos devuelve las filas dentro de un ResultSet (una tabla en
 // memoria)
 ResultSet rs = ps.executeQuery();
 System.out.println("=== CATÁLOGO DE LIBROS LEÍDO DESDE MYSQL ===");
 // PASO 4 (LEER): rs.next() baja a la fila siguiente.
 // Devuelve true si hay una fila más y false cuando ya no quedan:
 // por eso el while da una vuelta por cada libro y después termina
 while (rs.next()) {
 // Leemos las columnas de la fila en la que estamos, por su nombre
 // en MySQL
 // getInt para columnas de números
 int id = rs.getInt("id_libro");
 // getString para columnas de texto
 String titulo = rs.getString("titulo");
 String autor = rs.getString("autor");
 System.out.println("ID: " + id + " | Título: " + titulo
 + " | Autor: " + autor);
 }
 } catch (SQLException e) {
 // Si algo falla (contraseña mal, tabla mal escrita...), Java salta
 // aquí
 System.out.println("[X] Error al listar los libros: "
 + e.getMessage());
 }
 // PASO 5 (CERRAR): aquí ya está todo cerrado. El ResultSet se cierra
 // también él solo, porque se cierra junto con el PreparedStatement
 }
}
