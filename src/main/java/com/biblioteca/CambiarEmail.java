package com.biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CambiarEmail {
 public static void main(String[] args) {
 int idSocio;
 String emailNuevo;

 try (Scanner sc = new Scanner(System.in)) {
 System.out.print("ID del socio: ");
 try {
 idSocio = sc.nextInt();
 } catch (InputMismatchException e) {
 System.out.println("[!] El ID debe ser un número entero.");
 return;
 }
 sc.nextLine();

 System.out.print("Email nuevo: ");
 emailNuevo = sc.nextLine();
 }

 String url = "jdbc:mysql://localhost:3306/biblioteca";
 String usuario = "root";
 String password = "1234";
 String sql = "UPDATE usuario SET email = ? WHERE id_usuario = ?";

 try (Connection conexion = DriverManager.getConnection(url, usuario,
    password);
 PreparedStatement ps = conexion.prepareStatement(sql)) {
 ps.setString(1, emailNuevo);
 ps.setInt(2, idSocio);

 int filas = ps.executeUpdate();
 if (filas == 0) {
 System.out.println("[!] No existe el socio " + idSocio
 + ". Filas actualizadas: 0");
 } else {
 System.out.println("[OK] Email actualizado. Filas actualizadas: "
 + filas);
 }
 } catch (SQLException e) {
 System.out.println("[X] Error al cambiar el email: "
 + e.getMessage());
 }
 }
}
