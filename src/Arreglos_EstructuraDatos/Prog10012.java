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
public class Prog10012 {

    private static lectura leer = new lectura();
    
    public static void inicio(){
    int [] number = new int[7];
    
    System.out.println("============================");
    System.out.println("       DATOS DE ENTRADA:    ");    
    System.out.println("============================");
    System.out.println("Tamaño del arreglo: " + number.length);
        System.out.println("\nIngresar los valores del arreglo: ");
        
        for (int i = 0; i < number.length; i++) {
            number[i] = leer.entero();
            
            System.out.println("============================");
            System.out.println("       DATOS DE SALIDA:     ");
            System.out.println("============================");
            System.out.println("*Número* ["+ i +"]"+ number[i]);
            
        }
    }
    public static void main(String[] args) {
        inicio();
    }
    
}
