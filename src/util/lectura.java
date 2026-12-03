package util;

import java.io.FilterInputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/** Lee una línea por dato y permite corregir entradas inválidas. */
public class lectura implements AutoCloseable {

    public static final int MAX_ELEMENTOS = 1000;
    private static final Pattern COSTO = Pattern.compile("[+]?(?:[0-9]+(?:[.,][0-9]*)?|[.,][0-9]+)");

    private final Scanner sc = new Scanner(new FilterInputStream(System.in) {
        @Override
        public void close() {
            // La JVM conserva la propiedad de la entrada estándar.
        }
    }, StandardCharsets.UTF_8);

    public static void ejecutar(Consumer<lectura> ejercicio) {
        try (lectura entrada = new lectura()) {
            ejercicio.accept(entrada);
        } catch (FinEntrada e) {
            System.out.println("Fin de la entrada.");
        }
    }

    public String cadena() {
        if (!sc.hasNextLine()) {
            throw new FinEntrada();
        }
        return sc.nextLine();
    }

    public String cadenaMayuscula() {
        return cadena().toUpperCase(Locale.ROOT);
    }

    public String cadenaMinuscula() {
        return cadena().toLowerCase(Locale.ROOT);
    }

    public String texto(String pregunta) {
        while (true) {
            System.out.println(pregunta);
            String valor = cadena().strip();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Ingrese un texto no vacío.");
        }
    }

    public int entero() {
        return entero("Ingrese un entero:", Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int entero(String pregunta, int minimo, int maximo) {
        while (true) {
            System.out.println(pregunta);
            try {
                int valor = Integer.parseInt(cadena().strip());
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // Se muestra el mismo rango si el valor no es un entero válido.
            }
            System.out.println("Ingrese un entero entre " + minimo + " y " + maximo + ".");
        }
    }

    public int cantidad(String pregunta) {
        return entero(pregunta, 0, MAX_ELEMENTOS);
    }

    public static void validarCantidad(int cantidad) {
        if (cantidad < 0 || cantidad > MAX_ELEMENTOS) {
            throw new IllegalArgumentException("La cantidad debe estar entre 0 y " + MAX_ELEMENTOS + ".");
        }
    }

    public double decimal() {
        while (true) {
            System.out.println("Ingrese un número decimal:");
            try {
                double valor = Double.parseDouble(cadena().strip().replace(',', '.'));
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // Se vuelve a solicitar un número decimal.
            }
            System.out.println("Ingrese un número finito.");
        }
    }

    public BigDecimal costo(String pregunta) {
        while (true) {
            System.out.println(pregunta);
            String valor = cadena().strip();
            if (COSTO.matcher(valor).matches()) {
                try {
                    return new BigDecimal(valor.replace(',', '.')).setScale(2, RoundingMode.UNNECESSARY);
                } catch (ArithmeticException e) {
                    // Se rechazan los importes que requieren redondeo.
                }
            }
            System.out.println("Ingrese un costo no negativo con precisión de céntimos.");
        }
    }

    public char letra() {
        return texto("Ingrese una letra:").charAt(0);
    }

    public void cerrar() {
        close();
    }

    @Override
    public void close() {
        sc.close();
    }

    private static final class FinEntrada extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
