package com.proyecto.proyecto_musica.enums;

public enum TipoArtista {
    PRINCIPIANTE("Principiante"),
    INDEPENDIENTE("Independiente"),
    SEMIPROFESIONAL("Semiprofesional"),
    PROFESIONAL("Profesional");

    private final String displayName;

    TipoArtista(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}