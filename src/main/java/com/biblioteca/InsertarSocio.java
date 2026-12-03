package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertarSocio {
 public static void main(String[] args) {
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 String password = "1234";

 Scanner sc = new Scanner(System.in);
 System.out.print("ID del socio: ");
 int id = sc.nextInt();
 sc.nextLine();

 System.out.print("Nombre: ");
 String nombre = sc.nextLine();
 System.out.print("Email: ");
 String email = sc.nextLine();

 String sql = "INSERT INTO usuario (id_usuario, nombre, email) VALUES (?, ?, ?)";

 try (Connection conexion = DriverManager.getConnection(url, usuario,
 password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 ps.setInt(1, id);
 ps.setString(2, nombre);
 ps.setString(3, email);

 int filasInsertadas = ps.executeUpdate();
 System.out.println("[OK] Filas insertadas en MySQL: "
 + filasInsertadas);
 } catch (SQLException e) {
 System.out.println("[X] Error al insertar el socio: "
 + e.getMessage());
 }

 sc.close();
 }
}
