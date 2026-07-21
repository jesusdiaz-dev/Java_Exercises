package com.gymmanager.ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gymmanager.models.Clase;
import com.gymmanager.models.Profesor;

public class Ejercicio10_FlatMap {

    public static void ejecutar(List<Profesor> profesores, List<Clase> clases) {

        System.out.println("\n \nEjercicio 10------------------");

        // ### Ejercicio 10 — flatMap
        // Cada Profesor puede dictar varias Clases. A partir de una List<Profesor>,
        // obtené una lista plana (List<Clase>) de todas las clases del gimnasio,
        // sin duplicar profesores. 
        // Este es el que más problemas trae a nivel Jr
        // porque exige pensar en streams-de-streams.

        //## NOTA: 
        // Ejercicio 10: recibe List<Profesor> y List<Clase>, 
        // porque en el modelo actual Clase apunta a un Profesor (no al revés), 
        // así que vas a necesitar agrupar 
        // clases por profesor antes de aplanar.

        //  Profesor(int id, String nombre, String especialidad) {}
        //  Clase(int id, String nombre, Profesor profesor, int cupoMaximo,  int duracionMinutos) {}

        // Es mejor usar GroupingBy cuando devuelvo una lista porque es mas facil.

        Map<Profesor , List<Clase>> profesorConSusClases = clases.stream()
            .collect(Collectors.groupingBy( Clase::profesor));

        // Map<Profesor , List<Clase>> mapa2 = clases.stream()
        //     .collect(Collectors.toMap(
        //         Clase::profesor,
        //         c -> new ArrayList<>(List.of(c)),
        //         (listaExistente, listaNueva )->{
        //             listaExistente.addAll(listaNueva);
        //             return listaExistente;
        //         }
        // ));

        // Ahora sí, el flatMap: por cada Profesor (uno solo por persona,
        // sin duplicados) saco su List<Clase> del mapa y la "aplano"
        // dentro de un único stream de Clase.
        List<Clase> todasLasClases = profesores.stream()
                                                //listas del profesor o vacio
            .flatMap(profesor -> profesorConSusClases.getOrDefault(profesor, List.of()).stream())
            .collect(Collectors.toList());

        System.out.println("Cantidad de profesores: " + profesores.size());
        System.out.println("Cantidad de clases (aplanadas): " + todasLasClases.size());

        System.out.println("arreglo de clases aplanadas raw: ");
        todasLasClases.forEach(System.out::println);
        System.out.println("------ un poco mas bonito: ");
        todasLasClases.forEach(c ->
            System.out.println("  - " + c.nombre() + " (profesor: " + c.profesor().nombre() + ")"));


    }

}
