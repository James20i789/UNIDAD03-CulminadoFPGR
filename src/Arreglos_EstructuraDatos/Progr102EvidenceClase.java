/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Arreglos_EstructuraDatos;

import static Arreglos_EstructuraDatos.Prog101EvidenceClase.inicio;
import util.lectura;

/**
 *
 * @author James Rios
 */
public class Progr102EvidenceClase {
    //FACTORIAL
    private static lectura leer = new lectura();
    private static int[] numeros = new int[1000];
    private static int cantidad;

    public static void escribirArreglo() {
        System.out.println("Agregar valores al arreglo: ");
        for (int i = 0; i < cantidad; i++) {
            System.out.print("> numeros[" + i + "]:");
            numeros[i] = leer.entero();
        }
    }
    public static int imprimirArreglo() {
        System.out.println("\nRESULTADO: ");
       
        for (int i = 0; i < cantidad; i++) {
            int FACTORIAL = 1;
        
        for (int j = 1; j <= numeros[i]; j++) {
            FACTORIAL *= j;
           
        }
       System.out.println("Factorial: " + FACTORIAL);
   
    }
        return 0;
  
    }
    public static void inicio() {
        System.out.println("Cantidad de elementos: ");
        cantidad = leer.entero();
        escribirArreglo();
        imprimirArreglo();
        leer.cerrar();
    }

    public static void main(String[] args) {
        int cant;
        System.out.println("Ingresa la cantidad de los números: ");
        cant = leer.entero();
        inicio();
    }
}

