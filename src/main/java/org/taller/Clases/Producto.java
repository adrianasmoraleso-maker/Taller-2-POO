package org.taller.Clases;

public class Producto {
    public String nombre;
    public double precio;

    // Constructor que usa this para diferenciar parámetros de atributos
    public Producto(String nombre, double precio) {
        this.nombre = nombre;   // this.nombre = atributo del objeto
        this.precio = precio;   // nombre/precio sin this = parámetro del constructor
    }

    public void mostrarProducto() {
        System.out.println("Producto: " + this.nombre);
        System.out.println("Precio: $" + this.precio);
    }
}