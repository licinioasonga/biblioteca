package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BuscarSocioPorId {
 public static void main(String[] args) {
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 String password = "1234";

 Scanner sc = new Scanner(System.in);
 System.out.print("Escribe el ID del socio que buscas: ");
 int idBuscado = sc.nextInt();

 String sql = "SELECT nombre, email FROM usuario WHERE id_usuario = ?";

 try (Connection conexion = DriverManager.getConnection(url, usuario,
    password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 ps.setInt(1, idBuscado);

 ResultSet rs = ps.executeQuery();
 if (rs.next()) {
 System.out.println("[OK] Nombre: " + rs.getString("nombre"));
 System.out.println("Email: " + rs.getString("email"));
 } else {
 System.out.println("[!] No hay ningún socio con el ID "
 + idBuscado);
 }
 } catch (SQLException e) {
 System.out.println("[X] Error al buscar: " + e.getMessage());
 }

 sc.close();
 }
}
