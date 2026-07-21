package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Map;

import com.gymmanager.models.Turno;

public class Ejercicio14_Joining {

    public static void ejecutar(List<Turno> turnos) {

        System.out.println("Ejercicio 14 --------------------");

        // ### Ejercicio 14 (opcional, integrador) — Collectors.joining
        // Generá un string tipo "Yoga (3), Spinning (5), Funcional (2)" a partir del Map
        // del ejercicio 3, usando joining con separador.

        Map<String , Long> mapa = Ejercicio03_GroupingByCouting.getCantidadTurnosPorClase(turnos);


        // mas versatil, convierte a Set<Map.Entry<Key,Value>> que es iterable
        // Opciones: mapa.entrySet().stream()... 
        
        // Sólo trabajar con los nombres de clase
        // mapa.keySet().stream()...
        
        // Sólo trabajar con los cupos
        // mapa.values().stream()...

        mapa.entrySet().stream()
            .map( entry -> entry.getKey() + " (" + entry.getValue() + ")")
            .forEach(System.out::println);
    }

}
