package Arreglos_EstructuraDatos;

import util.lectura;

public class Progr1002Example2 {

    public static void inicio() {
        lectura.ejecutar(entrada -> {
            int cantidad = entrada.cantidad("Cantidad de elementos a sumar:");
            int[] numeros = Arreglos.leerEnteros(entrada, cantidad);
            System.out.println("Sumatoria: " + Arreglos.sumar(numeros));
        });
    }

    public static void main(String[] args) {
        inicio();
    }
}
