package com.proyecto.proyecto_musica.models;

import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import jakarta.persistence.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "productores")
public class Productor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoArtista tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GeneroMusical genero;

    //1.Deque de artistas:
    @OneToMany(mappedBy = "productor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Artista> artistas = new ArrayList<>();

    //1.Constructor vacio:
    public Productor() {}

    //1.Constructor parametros:
    public Productor(String nombre, TipoArtista tipo, GeneroMusical genero) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.genero = genero;
    }

    //1.Metodo para obtener como deque:
    //2.Conversion a deque para usar iterador:
    public Deque<Artista> getArtistasAsDeque() {
        return new ArrayDeque<>(artistas);
    }

    //1.Agregar el artista al deque:
    public void agregarArtista(Artista artista) {
        artista.setProductor(this);
        this.artistas.add(artista);
    }

    //1.Getters y Setters (metodos set para cada atributo):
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
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", tipo=" + tipo +
                ", genero=" + genero +
                ", artistas=" + artistas.size() +
                '}';
    }
}