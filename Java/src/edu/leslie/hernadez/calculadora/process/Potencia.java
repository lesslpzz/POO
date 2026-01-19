package edu.leslie.hernadez.calculadora.process;

public class Potencia {
    public static double ejecutar(double base, double exponente) {
        if (exponente == 0) return 1;
        double resultado = base;


        for (int i = 1; i < exponente; i++) {

            resultado = Multiplicacion.ejecutar(resultado, base);
        }
        return resultado;
    }
}