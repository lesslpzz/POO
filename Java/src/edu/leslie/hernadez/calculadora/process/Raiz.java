package edu.leslie.hernadez.calculadora.process;

public class Raiz {

    public static double ejecutar(double numero) {
        if (numero < 0) return 0;

        double resultado = 0;
        double impar = 1;
        double valorActual = numero;


        while (valorActual >= impar) {
            valorActual = Resta.ejecutar(valorActual, impar);
            impar = Suma.ejecutar(impar, 2);
            resultado = Suma.ejecutar(resultado, 1);
        }

        return resultado;
    }
}