package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.gymmanager.models.Clase;
import com.gymmanager.models.Profesor;

public class Ejercicio07_map_toSet {

    public static void ejecutar (List<Clase> clases){
        // ### Ejercicio 7 — map
           // Cada Clase tiene un Profesor y cada Profesor una especialidad. 
           // A partir de una lista de clases, 
           // obtené el conjunto (sin duplicados) de todas las especialidades 
           // que se dictan en el gimnasio.
   
           //  por cada clase, agarro al profesor, y le pido su especialidad. uso Collectors.toSet()
   
           Set<String> especialidades = clases.stream()
               // .map(c -> c.profesor())
               .map(Clase::profesor)
               .map(Profesor::especialidad)
               .collect(Collectors.toSet());
   
           // Aca solo verifico que Yoga se repite 2 veces.
           // List<String> especialidades = clases.stream()
           //     .map(c -> c.profesor())
           //     .map(p -> p.especialidad())
           //     .collect(Collectors.toList());
           
           especialidades.forEach(System.out::println);
    }
}
