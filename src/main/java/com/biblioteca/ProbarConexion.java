package com.biblioteca;

import java.sql.Connection;
import java.sql.SQLException;

public class ProbarConexion {
 public static void main(String[] args) {
 try (Connection conexion = Conexion.obtener()) {
 System.out.println("[OK] Conectado");
 } catch (SQLException e) {
 System.out.println("[X] Error al conectar: " + e.getMessage());
 }
 }
}
