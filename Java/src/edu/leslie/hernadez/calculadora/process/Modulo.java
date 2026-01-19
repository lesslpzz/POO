package edu.leslie.hernadez.calculadora.process;

public class Modulo {
    public static double ejecutar(double dividendo, double divisor) {
        double residuo = Math.abs(dividendo);
        double d = Math.abs(divisor);


        while (residuo >= d) {
            residuo = Resta.ejecutar(residuo, d);
        }
        return residuo;
    }
}