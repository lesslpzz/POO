package com.example.tests; // Nombre del paquete según tu carpeta de tests

import edu.leslie.hernadez.actividad13_v2.model.Empleado;
import edu.leslie.hernadez.actividad13_v2.logica.LogicaService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class LogicaTest {
    LogicaService service = new LogicaService();

    @Test
    void testMoverCeros() {
        assertEquals(Arrays.asList(2,1,4,2,0,0), service.moverCerosDerecha(Arrays.asList(0,2,1,4,0,2)));
    }

    @Test
    void testLogicaCompleta() {
        List<Empleado> emps = Arrays.asList(
                new Empleado("Juan", 20, 30000, "Sistemas"),
                new Empleado("Juan", 35, 50000, "Ventas"),
                new Empleado("Maldonado", 35, 20000, "Sistemas")
        );

        assertEquals("Juan", service.mayorSalario(emps).getNombre());
        assertEquals(35, service.edadMasComun(emps));
    }
}