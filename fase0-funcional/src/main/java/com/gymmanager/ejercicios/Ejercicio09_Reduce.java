package com.gymmanager.ejercicios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gymmanager.models.Clase;
import com.gymmanager.models.Socio;
import com.gymmanager.models.Turno;

public class Ejercicio09_Reduce {

    public static void ejecutar(List<Turno> turnos) {

        // ### Ejercicio 9 — reduce
        // Calculá la duración total (en minutos) de todos los turnos del día usando reduce.
        // Después resolvé el mismo problema con Collectors.summingInt y compará legibilidad.
        // (reduce es el que más se salta en la práctica, pero es clave para entender el
        // patrón acumulador de streams).

        // public record Turno(int id, Clase clase, Socio socio, LocalDateTime horario) {}

        // -- - Versión minutos totales sin importar fecha ---

        Integer totalConReduce  = turnos.stream()
            .map(t -> t.clase().duracionMinutos())
            .reduce(0, // acumulador arranca en 0, va sumando
                ( acc, minutos  ) -> acc + minutos  );
        
        System.out.println("\nTotal (reduce): " + totalConReduce);
        
        // --- Versión con Collectors.summingInt ---
        int totalConCollector = turnos.stream()
            .collect(Collectors.summingInt(t -> t.clase().duracionMinutos()));

        System.out.println("\nTotal (summingInt): " + totalConCollector);


        // -- - Versión separado por fecha ---

        Map<LocalDate, Integer> mapaConToMap = turnos.stream().collect(
            Collectors.toMap( t-> t.horario().toLocalDate(), 
            t-> t.clase().duracionMinutos(),
            // Integer::sum
            (acc, minutos) -> acc + minutos
        )   
        );

        System.out.println("\nSeparados por fecha (toMap): " + mapaConToMap );
        
        Map<LocalDate, Integer> mapaConGroupingBy = turnos.stream()
            .collect(
                Collectors.groupingBy(t-> t.horario().toLocalDate(), // KEY
                Collectors.summingInt(t-> t.clase().duracionMinutos()))); // VALUE

        System.out.println("\nSeparados por fecha (groupingBy): " + mapaConGroupingBy+ "\n");

        


    }

}
