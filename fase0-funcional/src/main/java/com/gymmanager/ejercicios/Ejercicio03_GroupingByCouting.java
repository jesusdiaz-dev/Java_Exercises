package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gymmanager.models.Turno;

// ### Ejercicio 3 — groupingBy + counting
// A partir de esa misma lista de turnos, 
// contá cuántos turnos hay por clase (un Map<String, Long>).

public class Ejercicio03_GroupingByCouting {
    public static void ejecutar (List<Turno> turnos){
        
    System.out.println("\n \nEjercicio 3------------------");

    Map<String , Long> cantTurnosPorClase = turnos
                                            .stream()
                                            .collect(Collectors.groupingBy(
                                                turno -> turno.clase().nombre(), 
                                                Collectors.counting() ));
    
    cantTurnosPorClase.forEach( (clase,cant) ->{
        System.out.println("la clase " + clase + " tiene " + cant + (cant > 1 ? " turnos." : " turno"));
    });


    }

    public static Map<String , Long> getCantidadTurnosPorClase (List<Turno> turnos ){
       Map<String , Long> cantTurnosPorClase = turnos
                                            .stream()
                                            .collect(Collectors.groupingBy(
                                                turno -> turno.clase().nombre(), 
                                                Collectors.counting() ));
       return cantTurnosPorClase;                          
    }
}
