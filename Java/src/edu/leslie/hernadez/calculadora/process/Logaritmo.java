package edu.leslie.hernadez.calculadora.process;

public class Logaritmo {
    public static double ejecutar(double numero, double base) {
        if (numero <= 0 || base <= 1) return 0;
        double conteo = 0;
        double valor = numero;


        while (valor >= base) {
            valor = Division.ejecutar(valor, base);
            conteo = Suma.ejecutar(conteo, 1);
        }
        return conteo;
    }
}