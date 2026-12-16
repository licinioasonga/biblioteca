package com.biblioteca;

// El paquete (la carpeta) donde está esta clase

// La clase Producto es el «molde» de una fila de la tabla producto.
// Cada objeto Producto guardará en memoria los datos de UN producto.
public class Producto {
    // ATRIBUTOS: uno por cada columna de la tabla (private = solo se tocan desde
    // aquí)
    // La columna id_producto
    private int idProducto;
    // La columna nombre
    private String nombre;
    // La columna precio
    private double precio;
    // La columna stock
    private int stock;

    // CONSTRUCTOR 1, con el id: para los productos que LEEMOS de MySQL (ya tienen
    // su número)
    public Producto(int idProducto, String nombre, double precio, int stock) {
        // this.idProducto es el atributo; idProducto (sin this) es el dato que
        // llega
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // CONSTRUCTOR 2, sin el id: para un producto NUEVO que todavía no está en
    // MySQL
    public Producto(String nombre, double precio, int stock) {
        // El número lo pondrá MySQL al insertarlo. Mientras tanto, 0
        this.idProducto = 0;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // GETTERS: devuelven el valor de cada atributo
    public int getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // SETTERS: cambian el valor de un atributo
    // Este lo usaremos para guardar el número que nos dé MySQL al insertar
    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Un método propio: el precio con el 21 % de IVA
    public double calcularPrecioConIva() {
        return precio * 1.21;
    }

    // toString(): lo que se ve al hacer System.out.println(producto)
    @Override
    public String toString() {
        return "[#" + idProducto + "] " + nombre
                + " | " + String.format("%.2f", precio) + " €"
                + " | Stock: " + stock;
    }
}
