package edu.leslie.hernadez.calculadorav2.ui;

import edu.leslie.hernadez.calculadorav2.process.*;
import java.util.Scanner;

public class CLI {
    private static final Scanner scanner = new Scanner(System.in);

    public static void lanzarMenu() {
        while (true) {
            System.out.println("\n--- CALCULADORA SOLID ---");
            System.out.println("1. Suma\n2. Resta\n3. Multiplicación\n4. División");
            System.out.println("5. Potencia\n6. Módulo\n7. Raíz\n8. Logaritmo\n0. Salir");
            System.out.print("Seleccione opción: ");
            int opcion = scanner.nextInt();
            if (opcion == 0) break;

            Operacion op = null;
            switch (opcion) {
                case 1 -> op = new Suma();
                case 2 -> op = new Resta();
                case 3 -> op = new Multiplicacion();
                case 4 -> op = new Division();
                case 5 -> op = new Potencia();
                case 6 -> op = new Modulo();
                case 7 -> op = new Raiz();
                case 8 -> op = new Logaritmo();
            }

            if (op != null) {
                System.out.print("Número 1: ");
                double n1 = scanner.nextDouble();
                System.out.print("Número 2 (base/exponente): ");
                double n2 = scanner.nextDouble();
                System.out.println("Resultado: " + op.calcular(n1, n2));
            }
        }
    }
}