package Arreglos_EstructuraDatos;

import util.lectura;

public class Prog1001Example {

    public static void inicio() {
        lectura.ejecutar(entrada -> {
            System.out.println("Ingrese los siete valores del arreglo.");
            int[] numeros = Arreglos.leerEnteros(entrada, 7);
            Arreglos.mostrar(numeros);
        });
    }

    public static void main(String[] args) {
        inicio();
    }
}
