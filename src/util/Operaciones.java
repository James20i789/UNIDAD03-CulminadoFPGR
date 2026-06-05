/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;


/**
 *
 * @author James Rios
 */
public class Operaciones {
    //Reto Mayor - Create an array that must contain the following attributes
    private static lectura leer = new lectura();
    private static int n; //The variable iniciatized the quantitty of reg_product

    public static void reg_product(int n) {
        Product[] prod = new Product[n];
        String name;
        int quantity=0;
        double cost=0;

        System.out.println("\n====================================");
        System.out.println("========= REGISTER PRODUCTS =======");
        System.out.println("======================================");

        for (int i = 0; i < n; i++) {

            System.out.println("PRODUCT NUMBER: " + i);
            System.out.println("NAME: ");
            name = leer.cadena();
            System.out.println("QUANTITY: ");
            quantity = leer.entero();
            System.out.println("COST: ");
            cost = leer.decimal();

            prod[i] = new Product(name, quantity, cost);

        }
        System.out.println("\n=============================");
        System.out.println("       REGISTER PRODUCTS:   ");
        System.out.println("=============================");
        for (int i = 0; i < prod.length; i++) {
            System.out.println((i + i) + "." + prod[1].toString());
        }
    }

    public static void inicio() {
        System.out.println("Enter the number of products:  ");
        n = leer.entero();
        reg_product(n);
        leer.cerrar();

    }

}
