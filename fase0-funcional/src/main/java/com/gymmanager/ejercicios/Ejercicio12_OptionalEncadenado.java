package com.gymmanager.ejercicios;

import java.util.Optional;

import com.gymmanager.models.Profesor;
import com.gymmanager.models.Socio;

public class Ejercicio12_OptionalEncadenado {

    public record Socio(int id, String nombre, String plan, Optional<Profesor> profesorFavorito) {}
    public record Profesor(int id, String nombre, Optional<String> telefono) {}

    public static void ejecutar() {

        // ### Ejercicio 12 — Optional encadenado
        // Dado un Socio que puede tener un Optional<Profesor> profesorFavorito, y ese
        // profesor puede tener un Optional<String> telefono, escribí un método que
        // devuelva el teléfono del profesor favorito o "Sin datos" si falta cualquier
        // eslabón — usando .map() y .flatMap() encadenados, sin ningún if.
        //
        // Nota: para resolverlo vas a necesitar agregar el campo
        // Optional<Profesor> profesorFavorito a Socio, y Optional<String> telefono a Profesor.
        
        System.out.println("Ejercicio 12------------------");

        Profesor profesor1 = new Profesor(1, "Alejandro",  Optional.empty()) ;
        Profesor profesor2 = new Profesor(2, "Alejandro", Optional.of("22334455")  ) ;
        // Socio socio = new Socio(1, "Raul", "Premium", Optional.empty());
        // Socio socio = new Socio(1, "Raul", "Premium", Optional.of(profesor1));
        Socio socio = new Socio(1, "Raul", "Premium", Optional.of(profesor2));
        
        // no puedo porque map genera un Optional<Optional<String>>
        // Optional<String> telefono = socio.profesorFavorito.map(Profesor::telefono); 
        
        String telefono = socio.profesorFavorito.flatMap(Profesor::telefono).orElse("Sin datos");
        System.out.println("version orElse");
        System.out.println("Telefono : " + telefono);
        
        // Manera puramente funcional: 
        System.out.println("\nversion ifPresentOrElse");
        socio.profesorFavorito.flatMap(Profesor::telefono).ifPresentOrElse(
            t -> System.out.println("Telefono: " + t),
            () -> System.out.println("Sin datos")
        );






        // socio.profesorFavorito.flatMap(Profesor::telefono).ifPresent(t -> System.out.println("Telefono: " + t));        
        
        // String telefono = socio.profesorFavorito.flatMap(Profesor::telefono).orElse("Sin datos");
        // System.out.println("Telefono: " + telefono);

    }

}
