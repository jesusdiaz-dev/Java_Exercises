package com.gymmanager.models;

  // public record Socio implements Comparable<Socio>(int id, String nombre, String plan) {}

public record Socio(int id, String nombre, String plan) implements Comparable<Socio> {
    @Override
    public int compareTo(Socio otro) {
        // return Integer.compare(this.id, otro.id); // o el criterio que uses
        return Integer.compare(this.nombre.length(), otro.nombre.length()); // o el criterio que uses
    }
}
