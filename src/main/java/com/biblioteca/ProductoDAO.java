package com.biblioteca;

// La conexión abierta con MySQL
import java.sql.Connection;
// Las sentencias SQL con huecos ?
import java.sql.PreparedStatement;
// Las filas que nos devuelve un SELECT
import java.sql.ResultSet;
// El error que da JDBC si algo falla
import java.sql.SQLException;
// Para pedir a MySQL el número AUTO_INCREMENT (Día 23)
import java.sql.Statement;
// La lista de objetos
import java.util.ArrayList;

// EL «ENCARGADO DEL ALMACÉN» de la tabla producto.
// Es la ÚNICA clase que escribe SQL sobre esa tabla. Las demás clases solo le
// piden cosas.
public class ProductoDAO {
    // ===== 1. CREATE: guardar un producto nuevo =====
    // Recibe un objeto sin número, lo inserta y le apunta dentro el número que
    // pone MySQL
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO producto (nombre, precio, stock) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexionTienda();
                PreparedStatement ps = con.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
            // Los datos salen del objeto, con sus getters
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            int filas = ps.executeUpdate();
            // Leemos el número que ha puesto MySQL y lo guardamos en el objeto
            ResultSet rsClaves = ps.getGeneratedKeys();
            if (rsClaves.next()) {
                p.setIdProducto(rsClaves.getInt(1));
            }
            // true si se ha insertado 1 fila
            return filas == 1;
        } catch (SQLException e) {
            System.out.println("[X] [ProductoDAO] Error al insertar: "
                    + e.getMessage());
            return false;
        }
    }

    // ===== 2. READ (todos): traer toda la tabla como una lista de objetos =====
    public ArrayList<Producto> listarTodos() {
        // La lista empieza vacía. Si algo falla, devolvemos la lista vacía (nunca
        // null)
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT id_producto, nombre, precio, stock FROM producto ORDER BY "
                + "id_producto";
        try (Connection con = ConexionBD.obtenerConexionTienda();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            // Una vuelta por fila: el ayudante la convierte en objeto y la
            // guardamos
            while (rs.next()) {
                lista.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            System.out.println("[X] [ProductoDAO] Error al listar: "
                    + e.getMessage());
        }
        return lista;
    }

    // ===== 3. READ (uno): buscar un producto por su número =====
    // Devuelve el objeto, o null si no existe
    public Producto buscarPorId(int id) {
        Producto encontrado = null;
        String sql = "SELECT id_producto, nombre, precio, stock FROM producto WHERE "
                + "id_producto = ?";
        try (Connection con = ConexionBD.obtenerConexionTienda();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            // Por la clave primaria llega UNA fila o NINGUNA
            if (rs.next()) {
                encontrado = mapearProducto(rs);
            }
        } catch (SQLException e) {
            System.out.println("[X] [ProductoDAO] Error al buscar: "
                    + e.getMessage());
        }
        return encontrado;
    }

    // ===== 4. UPDATE: guardar en MySQL los datos que tiene AHORA el objeto =====
    public boolean actualizar(Producto p) {
        String sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ? WHERE "
                + "id_producto = ?";
        try (Connection con = ConexionBD.obtenerConexionTienda();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            // El último ?: el número del producto, para el WHERE
            ps.setInt(4, p.getIdProducto());
            // true solo si ha cambiado 1 fila (0 = ese número no existe)
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("[X] [ProductoDAO] Error al actualizar: "
                    + e.getMessage());
            return false;
        }
    }

    // ===== 5. DELETE: borrar un producto por su número =====
    public boolean eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try (Connection con = ConexionBD.obtenerConexionTienda();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            // true si existía y se ha borrado
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("[X] [ProductoDAO] Error al eliminar: "
                    + e.getMessage());
            return false;
        }
    }

    // ===== MÉTODO NUEVO: buscar productos cuyo nombre contiene un texto =====
    // Se pega DENTRO de la clase ProductoDAO, antes del ayudante mapearProducto
    public ArrayList<Producto> buscarPorNombre(String texto) {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT id_producto, nombre, precio, stock FROM producto WHERE nombre "
                + "LIKE ?";
        try (Connection con = ConexionBD.obtenerConexionTienda();
                PreparedStatement ps = con.prepareStatement(sql)) {
            // Los % se ponen en Java, al rellenar el hueco (Día 23)
            ps.setString(1, "%" + texto + "%");
            ResultSet rs = ps.executeQuery();
            // El MISMO ayudante de siempre: no repetimos las 4 lecturas de columnas
            while (rs.next()) {
                lista.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            System.out.println("[X] [ProductoDAO] Error al buscar por nombre: "
                    + e.getMessage());
        }
        return lista;
    }

    // ===== EL AYUDANTE: convierte la fila actual del ResultSet en un objeto
    // Producto =====
    // private: solo lo usa el propio DAO. Así las 4 lecturas de columnas se
    // escriben UNA sola vez
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        return new Producto(rs.getInt("id_producto"), rs.getString("nombre"),
                rs.getDouble("precio"), rs.getInt("stock"));
    }
}

