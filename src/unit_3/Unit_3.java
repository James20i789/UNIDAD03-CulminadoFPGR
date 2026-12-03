package unit_3;

import Arreglos_EstructuraDatos.Prog099;
import Arreglos_EstructuraDatos.Prog100;
import Arreglos_EstructuraDatos.Prog10012;
import Arreglos_EstructuraDatos.Prog1001Example;
import Arreglos_EstructuraDatos.Prog101EvidenceClase;
import Arreglos_EstructuraDatos.Progr1002Example;
import Arreglos_EstructuraDatos.Progr1002Example2;
import Arreglos_EstructuraDatos.Progr102EvidenceClase;
import Arreglos_EstructuraDatos.Progr103Example;
import Arreglos_EstructuraDatos.Progr3102RetoMayorEvidence;
import java.util.List;

public final class Unit_3 {

    private static final String PAQUETE = "Arreglos_EstructuraDatos.";
    private static final List<Ejercicio> EJERCICIOS = List.of(
            new Ejercicio("Prog099", "Asignar y mostrar valores de un arreglo fijo", Prog099::inicio),
            new Ejercicio("Prog100", "Leer y confirmar cada posición de un arreglo fijo", Prog100::inicio),
            new Ejercicio("Prog10012", "Mostrar la lectura y confirmación por posición", Prog10012::inicio),
            new Ejercicio("Prog1001Example", "Leer primero y mostrar después un arreglo fijo", Prog1001Example::inicio),
            new Ejercicio("Prog101EvidenceClase", "Registrar y listar nombres", Prog101EvidenceClase::inicio),
            new Ejercicio("Progr1002Example", "Leer y mostrar un arreglo de tamaño elegido", Progr1002Example::inicio),
            new Ejercicio("Progr1002Example2", "Sumar los elementos de un arreglo", Progr1002Example2::inicio),
            new Ejercicio("Progr102EvidenceClase", "Calcular el factorial de cada entero", Progr102EvidenceClase::inicio),
            new Ejercicio("Progr103Example", "Ejecutar la variante de sumatoria", Progr103Example::inicio),
            new Ejercicio("Progr3102RetoMayorEvidence", "Registrar y listar productos", Progr3102RetoMayorEvidence::inicio)
    );

    private Unit_3() {
    }

    public static void main(String[] args) {
        if (args.length == 0 || (args.length == 1 && args[0].equals("--list"))) {
            mostrarUso();
            for (Ejercicio ejercicio : EJERCICIOS) {
                System.out.println(PAQUETE + ejercicio.nombre() + " — " + ejercicio.descripcion());
            }
            return;
        }

        if (args.length == 1) {
            if (args[0].equals("--help")) {
                mostrarUso();
                return;
            }
            for (Ejercicio ejercicio : EJERCICIOS) {
                if (args[0].equals(ejercicio.nombre()) || args[0].equals(PAQUETE + ejercicio.nombre())) {
                    ejercicio.ejecutar().run();
                    return;
                }
            }
        }

        System.err.println("Ejercicio u opción desconocidos. Consulte --list.");
        System.exit(2);
    }

    private static void mostrarUso() {
        System.out.println("Uso: java -jar Unit3.jar [--list | --help | <clase>]");
    }

    private record Ejercicio(String nombre, String descripcion, Runnable ejecutar) {
    }
}
