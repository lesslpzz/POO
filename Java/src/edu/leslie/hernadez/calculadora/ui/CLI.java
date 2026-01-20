package edu.leslie.hernadez.calculadora.ui;

import java.util.Scanner;
import edu.leslie.hernadez.calculadora.process.*;

public class CLI {
    private static Scanner scanner = new Scanner(System.in);

    public static void lanzarApp() {
        int opcion;
        do {
            System.out.println("\n--- CALCULADORA ---");
            System.out.println("1. Suma          2. Resta");
            System.out.println("3. Multiplicar   4. Dividir");
            System.out.println("5. Potencia      6. Módulo");
            System.out.println("7. Logaritmo     8. Raíz Cuadrada");
            System.out.println("9. Salir");

            opcion = (int) validarNumero("Selecciona una opción: ");

            if (opcion >= 1 && opcion <= 8) {
                iniciarCalculo(opcion);
            } else if (opcion != 9) {
                System.out.println("Error: Opción no válida.");
            }
        } while (opcion != 9);

        System.out.println("Programa finalizado. ¡Éxito, Leslie!");
    }

    private static void iniciarCalculo(int tipo) {
        String[] nombres = {"", "Suma", "Resta", "Multiplicación", "División", "Potencia", "Módulo", "Logaritmo", "Raíz"};
        System.out.println("\n--- MODO " + nombres[tipo].toUpperCase() + " ---");

        double acumulado = validarNumero("Ingresa el primer valor: ");

        // Si es Raíz, se ejecuta de inmediato y salimos al menú
        if (tipo == 8) {
            acumulado = Raiz.ejecutar(acumulado);
            System.out.println(">>> RESULTADO FINAL DE LA RAÍZ: " + acumulado);
            return;
        }

        System.out.println("(Introduce números y finaliza con '=')");
        while (true) {
            System.out.print("Siguiente valor (o '=' para resultado): ");
            String entrada = scanner.next();

            if (entrada.equals("=")) {
                System.out.println(">>> RESULTADO FINAL: " + acumulado);
                break;
            }

            try {
                double nuevo = Double.parseDouble(entrada);

                switch (tipo) {
                    case 1 -> acumulado = Suma.ejecutar(acumulado, nuevo);
                    case 2 -> acumulado = Resta.ejecutar(acumulado, nuevo);
                    case 3 -> acumulado = Multiplicacion.ejecutar(acumulado, nuevo);
                    case 4 -> {
                        if (nuevo == 0) System.out.println("Error: No se divide entre 0.");
                        else acumulado = Division.ejecutar(acumulado, nuevo);
                    }
                    case 5 -> acumulado = Potencia.ejecutar(acumulado, nuevo);
                    case 6 -> {
                        if (nuevo == 0) System.out.println("Error: Módulo entre 0 no definido.");
                        else acumulado = Modulo.ejecutar(acumulado, nuevo);
                    }
                    case 7 -> {
                        if (acumulado <= 0 || nuevo <= 1) System.out.println("Error: Datos inválidos para Log.");
                        else acumulado = Logaritmo.ejecutar(acumulado, nuevo);
                    }
                }
                System.out.println("Subtotal actual: " + acumulado);

            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número válido o '='.");
            }
        }
    }

    private static double validarNumero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Error: No se permiten letras.");
                scanner.next();
            }
        }
    }
}