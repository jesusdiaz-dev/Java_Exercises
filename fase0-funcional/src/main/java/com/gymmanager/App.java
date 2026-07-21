package com.gymmanager;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.gymmanager.ejercicios.Ejercicio01_FilterMap;
import com.gymmanager.ejercicios.Ejercicio02_GroupingBy;
import com.gymmanager.ejercicios.Ejercicio03_GroupingByCouting;
import com.gymmanager.ejercicios.Ejercicio04_Optional;
import com.gymmanager.ejercicios.Ejercicio05_Sorted_Comparator;
import com.gymmanager.ejercicios.Ejercicio06_Collectors_toMap;
import com.gymmanager.ejercicios.Ejercicio07_map_toSet;
import com.gymmanager.ejercicios.Ejercicio08_PartitioningBy;
import com.gymmanager.ejercicios.Ejercicio09_Reduce;
import com.gymmanager.ejercicios.Ejercicio10_FlatMap;
import com.gymmanager.ejercicios.Ejercicio11_MethodReferences;
import com.gymmanager.ejercicios.Ejercicio12_OptionalEncadenado;
import com.gymmanager.ejercicios.Ejercicio13_RecordsDTO;
import com.gymmanager.ejercicios.Ejercicio14_Joining;
import com.gymmanager.ejercicios.Extra_1_ComparingSocios;
import com.gymmanager.models.Clase;
import com.gymmanager.models.Profesor;
import com.gymmanager.models.Socio;
import com.gymmanager.models.Turno;

public class App {

    public static void main(String[] args) {
        List<Socio> socios = List.of(
            new Socio(1, "Matilde", "Premium"),
            new Socio(3, "Bruno", "Básico"),
            new Socio(2, "Carla", "Premium"),
            new Socio(1, "Otro Matilde", "Premium"), // id duplicado
            new Socio(1, "unomas Matilde", "Premium") // id duplicado
        );

        List<Profesor> profesores = List.of(
            new Profesor(1, "Diego", "Spinning"),
            new Profesor(2, "Elena", "Yoga"),
            new Profesor(3, "Marcos", "Yoga")

        );

        List<Clase> clases = List.of(
            new Clase(1, "Spinning 8am", profesores.get(0), 15 , 120),
            new Clase(2, "Yoga 10am", profesores.get(1), 10 , 120),
            new Clase(3, "Yoga 12am", profesores.get(2), 10, 120)
        );

        List<Turno> turnos = List.of(
            new Turno(1, clases.get(0), socios.get(0), LocalDateTime.of(2026,7,15,8,0)),
            new Turno(2, clases.get(0), socios.get(1), LocalDateTime.of(2026,7,15,8,0)),
            new Turno(3, clases.get(1), socios.get(2), LocalDateTime.of(2026,7,15,10,0)),
            new Turno(4, clases.get(0), socios.get(2), LocalDateTime.of(2026,7,16,8,0))
        );

        // Ejercicio01_FilterMap.ejecutar(socios);

        // Ejercicio02_GroupingBy.ejecutar(turnos);

        // Ejercicio03_GroupingByCouting.ejecutar(turnos);
        
        // int id = 1111;
        // Ejercicio04_Optional.ejecutar(socios, id);
        
        // Ejercicio05_Sorted_Comparator.ejecutar(turnos);

        // Ejercicio06_Collectors_toMap.ejecutar(socios);

        // Ejercicio07_map_toSet.ejecutar(clases);

        // Ejercicio08_PartitioningBy.ejecutar(socios);
        
        // Ejercicio09_Reduce.ejecutar(turnos);

        // Ejercicio10_FlatMap.ejecutar(profesores, clases);

        // Ejercicio11_MethodReferences.ejecutar(socios, turnos, clases);
        
        // Ejercicio12_OptionalEncadenado.ejecutar(); 
        
        // Ejercicio13_RecordsDTO.ejecutar(socios); 

        // Ejercicio14_Joining.ejecutar(turnos);

        // EXTRAS que voy agregando a medida que voy encontrando cositas

        // Extra_1_ComparingSocios.ejecutar(socios);
        
    




        

        

       
 
    }
}
