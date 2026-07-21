package com.gymmanager.ejercicios;

import java.util.Comparator;
import java.util.List;

import com.gymmanager.models.Socio;

public class Extra_1_ComparingSocios {

    public static void ejecutar (List<Socio> socios){
        List<Socio> sociosOrderedByDefault = socios.stream().sorted().toList();
        List<Socio> sociosOrderedByName = socios.stream().sorted(Comparator.comparing(Socio::nombre)).toList();
        
        System.out.println("Ordered By default : Length of name");
        System.out.println("Because I have implemented Comparable interface");
        sociosOrderedByDefault.forEach(System.out::println);
        System.out.println("------------------");
        System.out.println("Ordered By name");
        sociosOrderedByName.forEach(System.out::println);
    }
}
