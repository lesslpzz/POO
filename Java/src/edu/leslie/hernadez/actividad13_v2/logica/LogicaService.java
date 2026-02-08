package edu.leslie.hernadez.actividad13_v2.logica;

import edu.leslie.hernadez.actividad13_v2.model.Empleado;
import java.util.*;
import java.util.stream.Collectors;

public class LogicaService {

    public List<Integer> moverCerosDerecha(List<Integer> lista) {
        List<Integer> resultado = new ArrayList<>();
        int ceros = 0;
        for (int n : lista) {
            if (n != 0) resultado.add(n);
            else ceros++;
        }
        while (ceros-- > 0) resultado.add(0);
        return resultado;
    }

    public long contarPares(List<Integer> lista) {
        return lista.stream().filter(n -> n % 2 == 0).count();
    }

    public boolean esPalindromo(String cadena) {
        if (cadena == null) return false;
        String limpia = cadena.replace(" ", "").toLowerCase();
        String invertida = invertirCadena(limpia);
        return limpia.equals(invertida);
    }

    public int contarVocales(String cadena) {
        int contador = 0;
        String vocales = "aeiouAEIOU";
        for (char c : cadena.toCharArray()) {
            if (vocales.indexOf(c) != -1) contador++;
        }
        return contador;
    }

    public Empleado mayorSalario(List<Empleado> lista) {
        return lista.stream().max(Comparator.comparingDouble(Empleado::getSalario)).orElse(null);
    }

    public int edadMasComun(List<Empleado> lista) {
        if (lista.isEmpty()) return 0;
        return lista.stream()
                .collect(Collectors.groupingBy(Empleado::getEdad, Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse(0);
    }

    public double promedioEdad(List<Empleado> lista) {
        return lista.stream().mapToInt(Empleado::getEdad).average().orElse(0);
    }

    public double promedioSalario(List<Empleado> lista) {
        return lista.stream().mapToDouble(Empleado::getSalario).average().orElse(0);
    }

    public double promedioEdadGananMas25k(List<Empleado> lista) {
        return lista.stream().filter(e -> e.getSalario() > 25000)
                .mapToInt(Empleado::getEdad).average().orElse(0);
    }

    public List<Empleado> filtrarMenores25(List<Empleado> lista) {
        return lista.stream().filter(e -> e.getEdad() < 25).collect(Collectors.toList());
    }

    public long contarSistemas(List<Empleado> lista) {
        return lista.stream().filter(e -> e.getDepartamento().equalsIgnoreCase("sistemas")).count();
    }

    public String invertirCadena(String cadena) {
        String invertida = "";
        for (int i = cadena.length() - 1; i >= 0; i--) {
            invertida += cadena.charAt(i);
        }
        return invertida;
    }

    public int encontrarIndice(String cadena, char caracter) {
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == caracter) return i;
        }
        return -1;
    }

    public Empleado mayorSalarioMas30Anios(List<Empleado> lista) {
        return lista.stream().filter(e -> e.getEdad() > 30)
                .max(Comparator.comparingDouble(Empleado::getSalario)).orElse(null);
    }

    public Empleado menorSalarioEdadMenosComun(List<Empleado> lista) {
        if (lista.isEmpty()) return null;
        Map<Integer, Long> frecuencias = lista.stream()
                .collect(Collectors.groupingBy(Empleado::getEdad, Collectors.counting()));
        long minFrecuencia = frecuencias.values().stream().min(Long::compare).orElse(0L);

        return lista.stream()
                .filter(e -> frecuencias.get(e.getEdad()) == minFrecuencia)
                .min(Comparator.comparingDouble(Empleado::getSalario)).orElse(null);
    }
}