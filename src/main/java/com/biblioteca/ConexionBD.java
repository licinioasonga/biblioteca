package com.biblioteca;

// El paquete (la carpeta) donde está esta clase
//package com.cursojava;
// La conexión abierta con MySQL
import java.sql.Connection;
// El que abre la conexión
import java.sql.DriverManager;
// El error que da JDBC si algo falla
import java.sql.SQLException;
// La clase del Día 22: los datos para llegar a MySQL, en UN SOLO SITIO
public class ConexionBD {
 // Las direcciones de las bases de datos
 private static final String URL = "jdbc:mysql://localhost:3306/banco_jdbc";
 private static final String URL_BIBLIOTECA =
 "jdbc:mysql://localhost:3306/biblioteca";
 // NUEVO (Día 23): la tienda de hoy
 private static final String URL_TIENDA =
 "jdbc:mysql://localhost:3306/tienda_objetos";
 private static final String USUARIO = "root";
 // Cambia 1234 por TU contraseña
 private static final String PASSWORD = "1234";
 // La conexión con banco_jdbc (Día 22)
 public static Connection obtenerConexion() throws SQLException {
 return DriverManager.getConnection(URL, USUARIO, PASSWORD);
 }
 // La conexión con la biblioteca (Día 22)
 public static Connection obtenerConexionBiblioteca() throws SQLException {
 return DriverManager.getConnection(URL_BIBLIOTECA, USUARIO, PASSWORD);
 }
 // NUEVO (Día 23): la conexión con tienda_objetos
 public static Connection obtenerConexionTienda() throws SQLException {
 // Mismo usuario y contraseña: solo cambia la dirección
 return DriverManager.getConnection(URL_TIENDA, USUARIO, PASSWORD);
 }
}

