package com.gymmanager.ejercicios;

import java.util.Comparator;
import java.util.List;

import com.gymmanager.models.Turno;

public class Ejercicio05_Sorted_Comparator {

    public static void ejecutar(List<Turno> turnos){
         // ### Ejercicio 5 — sorted + Comparator
        // A partir de la lista de turnos, obtené una lista ordenada por horario 
        // (de más próximo a más lejano). 
        // Si dos turnos caen en el mismo horario, desempatá por nombre de clase.
        // List<Turno> turnosOrdenados = turnos.stream().sorted( Comparator.comparing(Turno::horario)).toList();
        List<Turno> turnosOrdenados = turnos.stream().sorted( 
            Comparator.comparing(Turno::horario)
                .thenComparing(t -> t.clase().nombre())
                .thenComparing(t -> t.socio().nombre(), Comparator.reverseOrder()) // String es comparable por char.
            ).toList();

        turnosOrdenados.forEach(t-> System.out.println(t.horario() +" - " + t.clase().nombre() + " - " + t.socio().nombre()));

    }
}
