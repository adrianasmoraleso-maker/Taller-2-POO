package org.taller.Clases;

public class Estudiante {
    public String nombre;
    public int edad;

    // Constructor con dos parámetros
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Constructor por defecto: delega al constructor principal usando this()
    public Estudiante() {
        this("Sin nombre", 0);  // llama al constructor de arriba
    }

    public void mostrarDetalles() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Edad: " + edad);
    }
}