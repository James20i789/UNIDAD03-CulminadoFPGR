package Arreglos_EstructuraDatos;

import util.lectura;

public class Prog100 {

    public static void inicio() {
        lectura.ejecutar(entrada -> {
            int[] numeros = new int[7];
            System.out.println("Tamaño del arreglo: " + numeros.length);
            for (int indice = 0; indice < numeros.length; indice++) {
                numeros[indice] = Arreglos.leerNumero(entrada, indice);
                Arreglos.mostrarNumero(indice, numeros[indice]);
            }
        });
    }

    public static void main(String[] args) {
        inicio();
    }
}
