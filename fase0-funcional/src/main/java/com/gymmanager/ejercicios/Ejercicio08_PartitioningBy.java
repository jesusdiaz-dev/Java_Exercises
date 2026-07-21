package com.gymmanager.ejercicios;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gymmanager.models.Socio;

public class Ejercicio08_PartitioningBy {

    public static void ejecutar(List<Socio> socios) {

        // ### Ejercicio 8 — partitioningBy
        // Dividí la lista de socios en dos grupos según sean del plan "Premium" o no,
        // usando partitioningBy, y obtené un Map<Boolean, List<Socio>>.
        Map<Boolean, List<Socio>> map = socios
                .stream().collect(Collectors.partitioningBy(s -> "Premium".equals(s.plan())));

        map.forEach((isPremium, listaDeSocios) -> {
            String text = isPremium ? "Premium" : "NO Premium X";
            System.out.println("Socios " + text);
            listaDeSocios.forEach(s -> System.out.println(s.nombre()));
            System.out.println("");
        });

    }

}