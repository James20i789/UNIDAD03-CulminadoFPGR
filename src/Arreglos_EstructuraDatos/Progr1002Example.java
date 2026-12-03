package Arreglos_EstructuraDatos;

import util.lectura;

public class Progr1002Example {

    public static void inicio() {
        lectura.ejecutar(entrada -> {
            int cantidad = entrada.cantidad("Cantidad de elementos:");
            Arreglos.mostrar(Arreglos.leerEnteros(entrada, cantidad));
        });
    }

    public static void main(String[] args) {
        inicio();
    }
}
