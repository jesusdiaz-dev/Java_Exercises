package com.gymmanager.ejercicios;

import java.util.List;

import com.gymmanager.models.Socio;

public class Ejercicio13_RecordsDTO {

    public record SocioDTO(int id, String nombre, String plan){};

    public static void ejecutar(List<Socio> socios) {

        System.out.println("Ejercicio 13 --------------------");

        // ### Ejercicio 13 — Records como DTO
        // Convertí Socio en un record SocioDTO(int id, String nombre, String plan).
        // Escribí un método que transforme List<Socio> (entidad) en List<SocioDTO>
        // usando streams. Esto es literalmente lo que vas a hacer todo el tiempo en
        // Fase 2 al separar entity de DTO.

        List<SocioDTO> sociosDTO = mapListToDtos(socios);

        System.out.println("\n Nombres de los socios: ");
        sociosDTO.forEach(s -> System.out.println(s.nombre()));        
    }

    private static List<SocioDTO> mapListToDtos (List<Socio> list){
        return list.stream().map(Ejercicio13_RecordsDTO::mapToDTO).toList();
    }

    private static SocioDTO mapToDTO ( Socio s ){
        return new SocioDTO(s.id(), s.nombre(), s.plan());
    }

}
