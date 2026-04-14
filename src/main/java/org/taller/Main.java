package org.taller;

import org.taller.Clases.Estudiante;
import org.taller.Clases.Producto;
import org.taller.Clases.EjemploStatic;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n-------------Taller 2: uso de this-------------\n");

        System.out.println("\nEjercicio 1: Producto\n");
        Producto p1 = new Producto("Teclado mecánico", 180000);
        Producto p2 = new Producto("Mouse inalámbrico", 75000);
        p1.mostrarProducto();
        p2.mostrarProducto();

        System.out.println("\nEjercicio 2: Estudiante con this()\n");
        Estudiante e1 = new Estudiante("Camila Torres", 20); // constructor directo
        Estudiante e2 = new Estudiante();                    // delega a través de this()
        e1.mostrarDetalles();
        e2.mostrarDetalles();

        System.out.println("\nEjercicio 3: Corrección de this en static\n");
        EjemploStatic obj = new EjemploStatic();
        obj.metodoCorregido();                        // método de instancia
        EjemploStatic.metodoStaticCorregido(obj);     // static con referencia

        System.out.println("\n[Nota] Un método static pertenece a la CLASE, no a un objeto,");
        System.out.println("por eso 'this' no existe en su contexto. Para acceder a un");
        System.out.println("atributo de instancia desde static se debe pasar el objeto.");
    }
}
