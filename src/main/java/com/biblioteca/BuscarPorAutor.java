package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BuscarPorAutor {
 public static void main(String[] args) {
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 String password = "1234";

 Scanner sc = new Scanner(System.in);
 System.out.print("Escribe el nombre del autor: ");
 String autor = sc.nextLine();
 String sql = "SELECT titulo FROM libro WHERE autor = ?";
 boolean encontrado = false;

 try (Connection conexion = DriverManager.getConnection(url, usuario,
    password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 ps.setString(1, autor);

 try (ResultSet rs = ps.executeQuery()) {
 while (rs.next()) {
 System.out.println("Título: " + rs.getString("titulo"));
 encontrado = true;
 }
 }

 if (!encontrado) {
 System.out.println("[!] No hay libros de " + autor);
 }
 } catch (SQLException e) {
 System.out.println("[X] Error al buscar por autor: "
 + e.getMessage());
 }

 sc.close();
 }
}
