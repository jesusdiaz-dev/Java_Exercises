package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gymmanager.models.Socio;

public class Ejercicio06_Collectors_toMap {

    public static void ejecutar(List<Socio> socios){
        // ### Ejercicio 6 — Collectors.toMap
        // Construí un Map<Integer, String> que asocie el id de cada socio con su nombre, 
        // a partir de la lista de socios. 
        // Contemplá qué pasa si hay ids duplicados (definí una estrategia de merge).

        Map<Integer, String> sociosConIDs = socios.stream()
        .collect(Collectors.toMap(
                Socio::id,
                Socio::nombre,
                (nombreExistente, nombreNuevo) -> nombreExistente + " , " + nombreNuevo 
        ));

        // Nota: 1er y 2do parametro son la clave, valor, 
        // 3er parametro es la estrategia de merge, para que no arroje una excepcion
        // en el caso de ids duplicados, que deberia hacer, ir sumandolos..

        sociosConIDs.forEach((id, nombre) -> System.out.println(id + " -> " + nombre));
    }
}
