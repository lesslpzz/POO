package edu.leslie.hernadez.calculadora.process;

public class Division {

    public static double ejecutar(double acumulado, double nuevo) {
        // El 'acumulado' es nuestro dividendo y 'nuevo' es el divisor
        double cociente = 0;
        double dividendo = Math.abs(acumulado);
        double divisor = Math.abs(nuevo);


        while (dividendo >= divisor) {
            dividendo -= divisor;
            cociente++;
        }


        if ((acumulado < 0) ^ (nuevo < 0)) {
            return -cociente;
        }

        return cociente;
    }
}