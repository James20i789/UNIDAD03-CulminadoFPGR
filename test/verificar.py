"""Verifica los puntos de entrada de Unidad 03 contra el JAR empaquetado."""

import math
import os
import subprocess
import unittest
from pathlib import Path


RAIZ = Path(__file__).resolve().parents[1]
JAR = Path(os.environ.get("UNIT3_JAR", RAIZ / "dist" / "Unit3.jar")).resolve()
PAQUETE = "Arreglos_EstructuraDatos."
SIETE_ENTEROS = "3\n-2\n0\n4\n5\n6\n7\n"
CASOS = {
    "Prog099": ("", "Número [4] = 14"),
    "Prog100": (SIETE_ENTEROS, "Número [6] = 7"),
    "Prog10012": (SIETE_ENTEROS, "Número [6] = 7"),
    "Prog1001Example": (SIETE_ENTEROS, "Elementos: 7\nNúmero [0] = 3"),
    "Prog101EvidenceClase": ("2\nAna María\nJosé Ríos\n", "Nombre [1] = José Ríos"),
    "Progr1002Example": ("3\n-2\n0\n7\n", "Número [2] = 7"),
    "Progr1002Example2": ("2\n-1\n3\n", "Sumatoria: 2"),
    "Progr102EvidenceClase": ("2\n0\n13\n", "0! = 1\n13! = 6227020800"),
    "Progr103Example": ("2\n1\n2\n", "Sumatoria: 3"),
    "Progr3102RetoMayorEvidence": (
        "1\nCuaderno\n2\n1.25\n", "1. Cuaderno | Cantidad: 2 | Costo unitario: S/ 1.25"
    ),
}


def ejecutar(*args, datos="", directo=False):
    lanzador = "-cp" if directo else "-jar"
    return subprocess.run(
        ["java", lanzador, str(JAR), *args],
        input=datos,
        capture_output=True,
        encoding="utf-8",
        timeout=10,
    )


class Unidad03(unittest.TestCase):
    def salida(self, *args, datos="", directo=False):
        proceso = ejecutar(*args, datos=datos, directo=directo)
        self.assertEqual(proceso.returncode, 0, proceso.stderr)
        self.assertEqual(proceso.stderr, "")
        return proceso.stdout

    def test_catalogo_y_opciones(self):
        catalogo = self.salida("--list")
        self.assertEqual(catalogo, self.salida())
        self.assertIn("Uso:", self.salida("--help"))
        nombres = [linea.split(" — ", 1)[0] for linea in catalogo.splitlines()[1:]]
        self.assertEqual(len(nombres), len(set(nombres)))
        self.assertEqual(set(nombres), {PAQUETE + clase for clase in CASOS})
        fuentes = RAIZ / "src" / PAQUETE.rstrip(".")
        clases = {
            ruta.stem for ruta in fuentes.glob("*.java")
            if "public static void main(" in ruta.read_text(encoding="utf-8")
        }
        self.assertEqual(clases, set(CASOS))
        for argumentos in [("no-existe",), ("--list", "sobrante")]:
            proceso = ejecutar(*argumentos)
            self.assertEqual(proceso.returncode, 2)
            self.assertIn("Consulte --list", proceso.stderr)

    def test_diez_ejercicios(self):
        for clase, (datos, esperado) in CASOS.items():
            with self.subTest(clase=clase):
                self.assertIn(esperado, self.salida(PAQUETE + clase, datos=datos))

    def test_arreglos_vacios_y_limite(self):
        cantidades = {
            "Prog101EvidenceClase": "Nombres registrados: 0",
            "Progr1002Example": "Elementos: 0",
            "Progr1002Example2": "Sumatoria: 0",
            "Progr103Example": "Sumatoria: 0",
            "Progr102EvidenceClase": "Factoriales calculados: 0",
            "Progr3102RetoMayorEvidence": "Productos registrados: 0",
        }
        for clase, esperado in cantidades.items():
            with self.subTest(clase=clase):
                resultado = self.salida(clase, datos="1001\n-1\ncero\n0\n")
                self.assertEqual(resultado.count("Ingrese un entero entre 0 y 1000."), 3)
                self.assertTrue(resultado.endswith(esperado + "\n"))
        salida = self.salida("Progr1002Example", datos="1000\n" + "1\n" * 1000)
        self.assertIn("Elementos: 1000", salida)
        self.assertIn("Número [999] = 1", salida)
        self.assertEqual(salida.count(" = 1\n"), 1000)

    def test_sumas_sin_desbordamiento(self):
        for clase in ("Progr1002Example2", "Progr103Example"):
            with self.subTest(clase=clase):
                for numero, suma in [(2147483647, 4294967294), (-2147483648, -4294967296)]:
                    salida = self.salida(clase, datos=f"2\n{numero}\n{numero}\n")
                    self.assertIn(f"Sumatoria: {suma}\n", salida)
        datos = "1\n2147483648\ntexto\n  7  \n"
        salida = self.salida("Progr103Example", datos=datos)
        self.assertEqual(salida.count("Ingrese un entero entre -2147483648 y 2147483647."), 2)
        self.assertIn("Sumatoria: 7", salida)

    def test_nombres_por_cantidad_real(self):
        datos = "3\n\nAna María\n  José Ríos  \nLuz\n"
        salida = self.salida(PAQUETE + "Prog101EvidenceClase", datos=datos, directo=True)
        self.assertIn("Ingrese un texto no vacío.", salida)
        self.assertIn("Nombre [0] = Ana María\nNombre [1] = José Ríos\nNombre [2] = Luz\n", salida)
        self.assertNotIn("Nombre [3]", salida)

    def test_factoriales_exactos(self):
        salida = self.salida("Progr102EvidenceClase", datos="3\n-1\n0\n13\n1001\n1000\n")
        self.assertEqual(salida.count("Cantidad de factoriales:"), 1)
        self.assertEqual(salida.count("Ingrese un entero entre 0 y 1000."), 2)
        self.assertIn(f"1000! = {math.factorial(1000)}\n", salida)

    def test_registro_de_productos(self):
        datos = "2\n   \nCuaderno\n-3\n5\nNaN\n-1\n1.255\n1,25\nLápiz\n0\n0.500\n"
        salida = self.salida("Progr3102RetoMayorEvidence", datos=datos)
        self.assertEqual(salida.count("Ingrese un costo no negativo"), 3)
        listado = (
            "Productos registrados: 2\n"
            "1. Cuaderno | Cantidad: 5 | Costo unitario: S/ 1.25\n"
            "2. Lápiz | Cantidad: 0 | Costo unitario: S/ 0.50\n"
        )
        self.assertTrue(salida.endswith(listado), salida)

    def test_fin_de_entrada(self):
        casos = {
            "Prog101EvidenceClase": ("2\nAna\n", "Nombres registrados:"),
            "Progr103Example": ("2\n5\n", "Sumatoria:"),
            "Progr3102RetoMayorEvidence": ("2\nCuaderno\n1\n2.00\nLápiz\n", "Productos registrados:"),
        }
        for clase, (datos, resultado) in casos.items():
            with self.subTest(clase=clase):
                salida = self.salida(clase, datos=datos)
                self.assertNotIn(resultado, salida)
                self.assertTrue(salida.endswith("Fin de la entrada.\n"))


if __name__ == "__main__":
    unittest.main()
