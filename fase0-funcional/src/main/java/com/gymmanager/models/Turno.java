package com.gymmanager.models;

import java.time.LocalDateTime;

public record Turno(int id, Clase clase, Socio socio, LocalDateTime horario) {}
