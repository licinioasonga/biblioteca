package com.biblioteca;

import java.sql.Connection;
// El que marca el número y abre la conexión
import java.sql.DriverManager;
// El error que da JDBC cuando algo sale mal
import java.sql.SQLException;
public class ConexionBasica {
 public static void main(String[] args) {
 // Los 3 datos que necesita Java para llegar a MySQL
 // La dirección se lee por trozos:
 // jdbc:mysql:// = hablamos con MySQL usando JDBC
 // localhost = MySQL está en nuestro propio ordenador
 // 3306 = el puerto (la «puerta») por la que escucha MySQL
 // biblioteca = la base de datos en la que queremos entrar
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 // El usuario administrador de MySQL
 String usuario = "root";
 // Cambia 1234 por TU contraseña de MySQL
 String password = "1234";
 // PASO 1 (CONECTAR): DriverManager abre la conexión con los 3 datos.
 // Va dentro de los paréntesis del try: es el «try con recursos».
 // Todo lo que se abre ahí, Java lo cierra solo al terminar el bloque
 try (Connection conexion = DriverManager.getConnection(url, usuario,
 password)) {
 // Si el programa llega a esta línea, es que MySQL ha abierto la
 // puerta
 System.out.println("[OK] Conexión con MySQL realizada correctamente " +
 "desde Java.");
 } catch (SQLException e) {
 // Si algo falla, Java salta aquí: contraseña mal, MySQL apagado,
 // base de datos que no existe... e.getMessage() nos dice qué ha
 // pasado
 System.out.println("[X] Error al conectar con MySQL: "
 + e.getMessage());
 }
 // PASO 5 (CERRAR): al llegar aquí, Java ya ha cerrado la conexión él solo
 }
}