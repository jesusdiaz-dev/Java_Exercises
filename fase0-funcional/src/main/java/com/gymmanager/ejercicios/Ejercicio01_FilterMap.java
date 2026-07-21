package com.gymmanager.ejercicios;

import java.util.List;

import com.gymmanager.models.Socio;

// ### Ejercicio 1 — filter + map
// Obtené una lista con los nombres de todos los socios cuyo plan sea "Premium".

public class Ejercicio01_FilterMap {
    public static void ejecutar(List<Socio> socios){

    System.out.println("\n \nEjercicio 1------------------");

    List<String> nombresPremium = socios.stream()
            .filter( s -> "Premium".equals(s.plan()))
            .map( Socio::nombre)
            .toList();

    nombresPremium.forEach(System.out::println);

    }
}
