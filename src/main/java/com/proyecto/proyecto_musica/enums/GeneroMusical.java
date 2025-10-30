package com.proyecto.proyecto_musica.enums;

public enum GeneroMusical {
    ROCK("Rock"),
    POP("Pop"),
    JAZZ("Jazz"),
    CLASICA("Música Clásica"),
    ELECTRONICA("Electrónica"),
    RAP("Rap"),
    REGGAETON("Reggaeton");

    private final String displayName;

    GeneroMusical(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}