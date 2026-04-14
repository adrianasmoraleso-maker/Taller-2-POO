package org.taller.Clases;

//Ejercicio 3: Uso incorrecto de this en método static

class EjemploStatic {
    String mensaje = "Hola desde instancia";

    // Version incorrecta (no compilaría):
    // static void metodoEstatico() {
    //     System.out.println(this.mensaje); // Esto daría un error: 'this' no puede usarse en contexto static
    // }

    // Version corregida: método static no puede referenciar atributos de instancia
    // La solución es convertirlo a método de instancia (quitar static):
    void metodoCorregido() {
        System.out.println(this.mensaje); // ahora esta correcto: es un método de instancia
    }

    // Si necesitamos que sea static, debemos recibir la instancia como parámetro:
    static void metodoStaticCorregido(EjemploStatic obj) {
        System.out.println(obj.mensaje); // accede al atributo mediante la referencia
    }
}