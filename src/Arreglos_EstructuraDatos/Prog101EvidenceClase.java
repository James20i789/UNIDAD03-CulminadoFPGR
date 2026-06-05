/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Arreglos_EstructuraDatos;

import util.lectura;

/**
 *private static lectura leer = new lectura();
 * @author James Rios
 */
public class Prog101EvidenceClase {

    private static lectura leer = new lectura();
    private static String[] name = new String [1000];
    //Ingresar 5 nombres - Pedir cuantos nombres ingresar, y que te lo imprima
    public static void inicio(int cant){
    String [] number = new String[5];
        System.out.println("Tamaño del arreglo: " + number.length);
        System.out.println("\nIngresar los valores del arreglo: ");
        
        for (int i = 0; i < number.length; i++) {
            System.out.println("Agregar el nombre: ");
            System.out.println(" ===== Nombre ====["+ i +"]: "); 
            number[i] = leer.cadena();
        }
        System.out.println("----------------------");
        System.out.println("    DATOS DE SALIDA:   ");
        System.out.println("-----------------------");
        System.out.println("\nResultados");
        for (int i = 0; i < number.length; i++) {
            System.out.println("==== Nombre ====["+ i +"]"+ number[i]);
    }
    }
    
    public static void main(String[] args) {
        int cant;
        System.out.println("Ingresa la cantidad de los nombres: ");
        cant = leer.entero();
        inicio(cant);
    }
    
}
