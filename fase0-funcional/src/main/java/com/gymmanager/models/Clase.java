package com.gymmanager.models;

public record Clase(int id, String nombre, Profesor profesor, int cupoMaximo,  int duracionMinutos) {}
