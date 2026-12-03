package Arreglos_EstructuraDatos;

import java.math.BigInteger;
import util.lectura;

public class Progr102EvidenceClase {

    private static final int MAX_FACTORIAL = 1000;

    public static void inicio() {
        lectura.ejecutar(entrada -> {
            int cantidad = entrada.cantidad("Cantidad de factoriales:");
            int[] numeros = new int[cantidad];
            for (int indice = 0; indice < numeros.length; indice++) {
                numeros[indice] = entrada.entero("Número [" + indice + "] para el factorial:", 0, MAX_FACTORIAL);
            }

            System.out.println("Factoriales calculados: " + numeros.length);
            for (int numero : numeros) {
                System.out.println(numero + "! = " + factorial(numero));
            }
        });
    }

    private static BigInteger factorial(int numero) {
        BigInteger resultado = BigInteger.ONE;
        for (int factor = 2; factor <= numero; factor++) {
            resultado = resultado.multiply(BigInteger.valueOf(factor));
        }
        return resultado;
    }

    public static void main(String[] args) {
        inicio();
    }
}
