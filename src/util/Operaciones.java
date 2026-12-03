package util;

import java.math.BigDecimal;

public class Operaciones {

    public static void inicio() {
        lectura.ejecutar(entrada -> registrar(entrada, entrada.cantidad("Cantidad de productos:")));
    }

    public static void reg_product(int cantidad) {
        lectura.validarCantidad(cantidad);
        lectura.ejecutar(entrada -> registrar(entrada, cantidad));
    }

    private static void registrar(lectura entrada, int cantidad) {
        Product[] productos = new Product[cantidad];
        for (int indice = 0; indice < productos.length; indice++) {
            System.out.println("Producto " + (indice + 1));
            String nombre = entrada.texto("Nombre:");
            int unidades = entrada.entero("Cantidad:", 0, Integer.MAX_VALUE);
            BigDecimal costo = entrada.costo("Costo unitario (S/):");
            productos[indice] = new Product(nombre, unidades, costo);
        }

        System.out.println("Productos registrados: " + productos.length);
        for (int indice = 0; indice < productos.length; indice++) {
            System.out.println((indice + 1) + ". " + productos[indice]);
        }
    }
}
