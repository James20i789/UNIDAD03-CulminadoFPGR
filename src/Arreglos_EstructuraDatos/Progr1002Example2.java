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
public class Progr1002Example2 {
private static lectura leer = new lectura();
    private static int[] numeros = new int[1000];
    private static int cantidad;
    
    public static void escribirArreglos(){
        System.out.println("Agregar valores al arreglo: ");
        for (int i = 0; i < cantidad; i++) {
            System.out.println("*Número* ["+ i +"]: ");
            numeros[i]=leer.entero();
        }
    }
    public static void imprimirArreglos(){
         System.out.println("\nRESULTADOS: ");
        int suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma+=numeros[i];   
        }
        System.out.println("Sumatoria: "+suma);
        
    }
    public static void inicio(){
        System.out.println("Cuantos elementos deseas ingresar: ");
        cantidad = leer.entero();
        escribirArreglos(); 
        imprimirArreglos();
        leer.cerrar();
        
    }
    public static void main(String[] args) {
        inicio();
    }
    
}
