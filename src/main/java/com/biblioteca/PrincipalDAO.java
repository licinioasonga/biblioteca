package com.biblioteca;

// Solo necesitamos ArrayList: ¡ni un import de java.sql!
import java.util.ArrayList;

// El programa principal: trabaja con OBJETOS y le pide todo al DAO. Cero SQL
public class PrincipalDAO {
    public static void main(String[] args) {
        // «Contratamos» al encargado del almacén: un objeto ProductoDAO
        ProductoDAO dao = new ProductoDAO();
        // 1. CREATE: un producto nuevo (sin número)
        System.out.println("=== 1. INSERTAR ===");
        Producto disco = new Producto("Disco SSD NVMe 1TB", 79.90, 14);
        if (dao.insertar(disco)) {
            System.out.println("[OK] Insertado: " + disco);
        }
        // 2. READ (todos): el catálogo completo
        System.out.println("=== 2. LISTAR TODO ===");
        ArrayList<Producto> todos = dao.listarTodos();
        for (Producto p : todos) {
            System.out.println(p);
        }
        // 3. READ (uno) + UPDATE: buscamos el disco, lo cambiamos en Java y lo
        // guardamos
        System.out.println("=== 3. BUSCAR Y ACTUALIZAR ===");
        Producto encontrado = dao.buscarPorId(disco.getIdProducto());
        if (encontrado != null) {
            encontrado.setPrecio(69.90);
            encontrado.setStock(20);
            if (dao.actualizar(encontrado)) {
                System.out.println("[OK] Actualizado: "
                        + dao.buscarPorId(encontrado.getIdProducto()));
            }
        }
        // 4. DELETE: borramos el disco para dejar la tabla como estaba
        System.out.println("=== 4. ELIMINAR ===");
        if (dao.eliminar(disco.getIdProducto())) {
            System.out.println("[OK] Producto " + disco.getIdProducto()
                    + " eliminado.");
        }
        System.out.println("Productos que quedan: " + dao.listarTodos().size());
    }
}
