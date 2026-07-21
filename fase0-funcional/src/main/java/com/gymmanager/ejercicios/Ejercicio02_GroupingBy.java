package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gymmanager.models.Turno;

// ### Ejercicio 2 — groupingBy
// Agrupá los turnos por nombre de clase, obteniendo un Map<String, List<Turno>>.

public class Ejercicio02_GroupingBy {
    public static void ejecutar(List<Turno> turnos){

    System.out.println("\n \nEjercicio 2------------------");

    Map<String , List<Turno>> groupedList = turnos.stream().collect(Collectors.groupingBy( turno -> turno.clase().nombre()));

    System.out.println("Cantidad de clases: ");
    System.out.println(groupedList.keySet().size());

    // Con programacion funcional
    groupedList.forEach((clase, listaTurnos)->{
        System.out.println(clase+ " : ");
        listaTurnos.forEach(t ->
            System.out.println("  - " + t.socio().nombre() + " (" + t.horario() + ")"));
    });

    // Iterando con forEach (como sabia hacerlo antes)
    // for (String key : groupedList.keySet()) {
    //     System.out.println(key + ": ");
    //     System.out.println(groupedList.get(key));
    //     groupedList.get(key).forEach(t ->
    //         System.out.println("  - " + t.socio().nombre() + " (" + t.horario() + ")")
    //     );
    // }

    }
}
