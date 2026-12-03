package Arreglos_EstructuraDatos;

import util.lectura;

public class Prog101EvidenceClase {

    public static void inicio(int cantidad) {
        lectura.validarCantidad(cantidad);
        lectura.ejecutar(entrada -> listarNombres(entrada, cantidad));
    }

    private static void listarNombres(lectura entrada, int cantidad) {
        String[] nombres = new String[cantidad];
        for (int indice = 0; indice < nombres.length; indice++) {
            nombres[indice] = entrada.texto("Nombre [" + indice + "]:");
        }

        System.out.println("Nombres registrados: " + nombres.length);
        for (int indice = 0; indice < nombres.length; indice++) {
            System.out.println("Nombre [" + indice + "] = " + nombres[indice]);
        }
    }

    public static void inicio() {
        lectura.ejecutar(entrada -> listarNombres(entrada, entrada.cantidad("Cantidad de nombres:")));
    }

    public static void main(String[] args) {
        inicio();
    }
}
