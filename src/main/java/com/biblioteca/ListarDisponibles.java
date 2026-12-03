package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ListarDisponibles {
 public static void main(String[] args) {
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 String password = "1234";
 String sql = "SELECT titulo, autor FROM libro WHERE disponible = TRUE";
 int contador = 0;

 try (Connection conexion = DriverManager.getConnection(url, usuario,
    password);
 PreparedStatement ps = conexion.prepareStatement(sql);
 ResultSet rs = ps.executeQuery()) {
 while (rs.next()) {
 System.out.println("Título: " + rs.getString("titulo")
 + " | Autor: " + rs.getString("autor"));
 contador++;
 }
 System.out.println("Libros disponibles: " + contador);
 } catch (SQLException e) {
 System.out.println("[X] Error al listar los libros disponibles: "
 + e.getMessage());
 }
 }
}
