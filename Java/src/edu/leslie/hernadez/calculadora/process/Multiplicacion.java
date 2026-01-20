package edu.leslie.hernadez.calculadora.process;

public class Multiplicacion {

    public static double ejecutar(double acumulado, double nuevo) {
        double resultado = 0;


        double veces = Math.abs(nuevo);

        for (int i = 0; i < veces; i++) {
            resultado += acumulado;
        }


        if (nuevo < 0) {
            return -resultado;
        }

        return resultado;
    }
}
