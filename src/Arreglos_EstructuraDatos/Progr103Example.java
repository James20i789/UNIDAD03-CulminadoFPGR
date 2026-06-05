/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Arreglos_EstructuraDatos;

import util.lectura;

/**
 *
 * @author Usuario
 */
public class Progr103Example {
    private static lectura leer = new lectura();
    private static int[] numero = new int[1000];
    private static int index;

    public static void LecturaDatos() {

        System.out.println("\nIngresar Datos");
        for (int i = 0; i < index; i++) {
            System.out.println("* numero [" + i + "] :");
            numero[i] = leer.entero();

        }
    
    

    }

    

    public static void ImpresionDatos() {
        System.out.println("\nResultado");
        int suma = 0;
        for (int i = 0; i < index; i++) {
            suma += numero[i];
        }
        System.out.println("Result :" + suma);
    }

    public static void inicio() {
        System.out.println("Ingrese la cantidad de datos a sumar");
        index = leer.entero();
        LecturaDatos();
        ImpresionDatos();
        leer.cerrar();
    }

    public static void main(String[] args) {
        inicio();
    }
}

    
