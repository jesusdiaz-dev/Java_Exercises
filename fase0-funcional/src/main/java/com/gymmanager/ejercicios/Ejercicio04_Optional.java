package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Optional;

import com.gymmanager.models.Socio;

// ### Ejercicio 4 — Optional
// Escribí un método buscarSocioPorId(List<Socio> socios, int id) que devuelva un Optional<Socio>, sin usar .get() a ciegas en el caller.

public class Ejercicio04_Optional {
    public static void ejecutar(List<Socio> socios, int id){

    System.out.println("\n \nEjercicio 4------------------");

    Optional<Socio> socio = socios.stream().filter(s -> id == s.id()).findFirst();

    if(socio.isPresent()){
        System.out.println("El socio es: " + socio.get());
    }else{
        System.out.println("No se encontró ningun socio con ese id");
    }

    }
}
