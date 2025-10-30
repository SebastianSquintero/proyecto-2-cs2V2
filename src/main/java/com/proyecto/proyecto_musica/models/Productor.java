package com.proyecto.proyecto_musica.models;

import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.ArrayList;

public class Productor {
    private Long id;
    private String nombre;
    private TipoArtista tipo;
    private GeneroMusical genero;
    private List<Artista> artistas = new ArrayList<>();

    // Constructores
    public Productor() {}

    public Productor(String nombre, TipoArtista tipo, GeneroMusical genero) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.genero = genero;
    }

    //1.Metodo para obtener como deque
    public Deque<Artista> getArtistasAsDeque() {
        return new ArrayDeque<>(artistas);
    }

    //1.Agregar artista al deque
    public void agregarArtista(Artista artista) {
        artista.setProductor(this);
        this.artistas.add(artista);
    }

    // Getters y Setters (metodos set)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public TipoArtista getTipo() { return tipo; }
    public void setTipo(TipoArtista tipo) { this.tipo = tipo; }

    public GeneroMusical getGenero() { return genero; }
    public void setGenero(GeneroMusical genero) { this.genero = genero; }

    public List<Artista> getArtistas() { return artistas; }
    public void setArtistas(List<Artista> artistas) { this.artistas = artistas; }

    @Override
    public String toString() {
        return "Productor{" +
                "nombre='" + nombre + '\'' +
                ", tipo=" + tipo.getDisplayName() +
                ", genero=" + genero.getDisplayName() +
                ", artistas=" + artistas.size() +
                '}';
    }
}