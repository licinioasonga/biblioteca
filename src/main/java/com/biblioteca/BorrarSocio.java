package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class BorrarSocio {
 public static void main(String[] args) {
 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 String password = "1234";

 Scanner sc = new Scanner(System.in);
 System.out.print("ID del socio que se va a borrar: ");
 int idSocio = sc.nextInt();

 String sql = "DELETE FROM usuario WHERE id_usuario = ?";

 try (Connection conexion = DriverManager.getConnection(url, usuario,
 password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 ps.setInt(1, idSocio);

 int filas = ps.executeUpdate();

 if (filas == 0) {
 System.out.println("[!] El socio " + idSocio
 + " no existe. Filas borradas: 0");
 } else {
 System.out.println("[OK] Socio " + idSocio
 + " borrado. Filas borradas: " + filas);
 }
 } catch (SQLException e) {
 System.out.println("[X] Error al borrar: " + e.getMessage());
 }

 sc.close();
 }
}
