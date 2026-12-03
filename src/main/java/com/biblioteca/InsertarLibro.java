package com.biblioteca;

// El paquete (la carpeta) donde está esta clase

// La conexión abierta con MySQL
import java.sql.Connection;
// El que abre la conexión
import java.sql.DriverManager;
// La sentencia SQL con huecos ?
import java.sql.PreparedStatement;
// El error que da JDBC si algo falla
import java.sql.SQLException;
// Para leer lo que se escribe por teclado (Día 2)
import java.util.Scanner;
public class InsertarLibro {
 public static void main(String[] args) {
 // Los datos para llegar a MySQL
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 // Cambia 1234 por TU contraseña
 String password = "1234";
 // Pedimos por teclado los datos del libro nuevo
Scanner sc = new Scanner(System.in);
 System.out.print("ID del libro: ");
 // nextInt() lee el número...
 int id = sc.nextInt();
 // ...pero deja el Enter pendiente: esta línea lo «limpia»
 sc.nextLine();
 System.out.print("Título: ");
 // nextLine() lee la línea entera, con sus espacios
 String titulo = sc.nextLine();
 System.out.print("Autor: ");
 String autor = sc.nextLine();
 // El INSERT lleva un ? en el sitio de cada dato: 4 columnas = 4 huecos.
 // Es como un formulario con 4 casillas vacías que rellenamos después
 String sql = "INSERT INTO libro (id_libro, titulo, autor, disponible) " +
 "VALUES (?, ?, ?, ?)";
 // PASO 1 (CONECTAR) y PASO 2 (PREPARAR)
 try (Connection conexion = DriverManager.getConnection(url, usuario,
 password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 // Rellenamos cada casilla ? por su número de posición. ¡La primera es
 // la 1, no la 0!
 // Se usa el set... del tipo del dato: setInt (números), setString
 // (textos)...
 // Casilla 1 (id_libro): el número que ha escrito el usuario
 ps.setInt(1, id);
 // Casilla 2 (titulo)
 ps.setString(2, titulo);
 // Casilla 3 (autor)
 ps.setString(3, autor);
 // Casilla 4 (disponible): un libro nuevo está en la estantería
 ps.setBoolean(4, true);
 // PASO 3 (EJECUTAR): para INSERT, UPDATE y DELETE se usa
 // executeUpdate().
 // Devuelve un número: cuántas filas ha cambiado MySQL (aquí, 1)
 int filasInsertadas = ps.executeUpdate();
 System.out.println("[OK] Filas insertadas en MySQL: "
 + filasInsertadas);
 // No hay PASO 4 (LEER): un INSERT no devuelve filas que recorrer
 } catch (SQLException e) {
 // Por ejemplo: si ese ID ya existe, MySQL lo rechaza y Java salta
 // aquí
 System.out.println("[X] Error al insertar el libro: "
 + e.getMessage());
 }
 // PASO 5 (CERRAR): Java ya ha cerrado la sentencia y la conexión.
 // Cerramos el Scanner
 sc.close();
 }
}