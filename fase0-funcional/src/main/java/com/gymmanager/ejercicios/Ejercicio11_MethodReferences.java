package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.gymmanager.models.Clase;
import com.gymmanager.models.Profesor;
import com.gymmanager.models.Socio;
import com.gymmanager.models.Turno;

public class Ejercicio11_MethodReferences {

    public static void ejecutar(List<Socio> socios, List<Turno> turnos, List<Clase> clases) {

        // ### Ejercicio 11 — Method references explícitos
        // Tomá 3 de los ejercicios anteriores (por ejemplo el 1, el 5 y el 7) y reescribí
        // las lambdas como method references donde sea posible (Socio::getNombre,
        // Turno::getHorario, etc.). Identificá en qué casos NO se puede usar method
        // reference y por qué.

        // el 1 ya estaba hecho con method reference
        Ejercicio01_FilterMap.ejecutar(socios);

        // El 5 tambien, pero vale aclarar que aca no peudo usar method reference, 
        // porque t -> t.socio().nombre() es una cadena de llamadas
        Ejercicio05_Sorted_Comparator.ejecutar(turnos);

        // el 7 ya estaba hecho con method reference
        Ejercicio07_map_toSet.ejecutar(clases);

    }

}
