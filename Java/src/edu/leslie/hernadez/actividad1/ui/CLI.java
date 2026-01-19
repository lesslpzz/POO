package edu.leslie.hernadez.actividad1.ui;

import edu.leslie.hernadez.actividad1.data.Auto;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

public class CLI {
    private static Auto[] inventario = {
            new Auto("Toyota", "Corolla", 350000),
            new Auto("Honda", "Civic", 380000),
            new Auto("Nissan", "Sentra", 320000),
            new Auto("Ford", "Mustang", 950000),
            new Auto("Chevrolet", "Aveo", 250000),
            new Auto("Mazda", "3", 400000),
            new Auto("Volkswagen", "Jetta", 360000),
            new Auto("Hyundai", "Elantra", 330000),
            new Auto("Kia", "Rio", 280000),
            new Auto("Tesla", "Model 3", 1100000)
    };

    public static void LaunchApp() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Auto> carrito = new ArrayList<>();

        System.out.println("--- BIENVENIDO AL LOTE DE AUTOS ---");
        System.out.print("Ingrese el nombre del cliente: ");
        String nombreCliente = scanner.nextLine();

        boolean continuarComprando = true;

        while (continuarComprando) {
            System.out.println("\n--- VEHÍCULOS DISPONIBLES ---");
            for (int i = 0; i < inventario.length; i++) {
                System.out.println((i + 1) + ". " + inventario[i]);
            }
            System.out.println("0. SALIR (Finalizar selección)"); // Opción separada visualmente
            System.out.print("Seleccione el número del auto (1-10): ");

            try {
                String entrada = scanner.next();
                int opcion = Integer.parseInt(entrada);

                if (opcion == 0) {
                    continuarComprando = false; // El usuario eligió salir directamente
                } else if (opcion > 0 && opcion <= inventario.length) {
                    carrito.add(inventario[opcion - 1]);
                    System.out.println("¡" + inventario[opcion - 1].marca + " agregado!");

                    // --- VALIDACIÓN ESTRICTA DE S/N ---
                    boolean respuestaValida = false;
                    while (!respuestaValida) {
                        System.out.print("¿Desea agregar otro auto? (s/n): ");
                        String respuesta = scanner.next().toLowerCase();

                        if (respuesta.equals("s")) {
                            respuestaValida = true; // Continúa el ciclo principal
                        } else if (respuesta.equals("n")) {
                            respuestaValida = true;
                            continuarComprando = false; // Rompe el ciclo principal
                        } else {
                            System.out.println("Error: Opción no válida. Debes responder 's' para sí o 'n' para no.");
                        }
                    }
                } else {
                    System.out.println("Error: Esa opción no existe. Elige un número del 1 al 10, o 0 para salir.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: No puedes usar letras en el menú principal. Por favor, elige un número.");
            }
        }

        generarTicket(nombreCliente, carrito);
    }

    private static void generarTicket(String cliente, ArrayList<Auto> compra) {
        if (compra.isEmpty()) {
            System.out.println("\nNo se seleccionó ningún vehículo. ¡Vuelva pronto!");
            return;
        }

        System.out.println("\n================================");
        System.out.println("        TICKET DE VENTA");
        System.out.println("================================");
        System.out.println("Fecha: " + new Date());
        System.out.println("Cliente: " + cliente);
        System.out.println("--------------------------------");

        double total = 0;
        for (Auto a : compra) {
            System.out.println("- " + a.marca + " " + a.modelo + " : $" + a.precio);
            total += a.precio;
        }

        System.out.println("--------------------------------");
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("================================");
    }
}