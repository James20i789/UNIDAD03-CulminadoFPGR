package Arreglos_EstructuraDatos;

import util.lectura;

final class Arreglos {

    private Arreglos() {
    }

    static int leerNumero(lectura entrada, int indice) {
        return entrada.entero("Número [" + indice + "]:", Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    static int[] leerEnteros(lectura entrada, int cantidad) {
        int[] numeros = new int[cantidad];
        for (int indice = 0; indice < numeros.length; indice++) {
            numeros[indice] = leerNumero(entrada, indice);
        }
        return numeros;
    }

    static void mostrarNumero(int indice, int numero) {
        System.out.println("Número [" + indice + "] = " + numero);
    }

    static void mostrar(int[] numeros) {
        System.out.println("Elementos: " + numeros.length);
        for (int indice = 0; indice < numeros.length; indice++) {
            mostrarNumero(indice, numeros[indice]);
        }
    }

    static long sumar(int[] numeros) {
        long suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        return suma;
    }
}
