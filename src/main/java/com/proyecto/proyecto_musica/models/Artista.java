package com.proyecto.proyecto_musica.models;

import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.function.Function;

public class Artista {
    private Long id;
    private String nombre;
    private TipoArtista tipo;
    private GeneroMusical genero;
    private List<Integer> reproducciones = new ArrayList<>();
    private Productor productor;

    // Constructores
    public Artista() {}

    public Artista(String nombre, TipoArtista tipo, GeneroMusical genero) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.genero = genero;
    }

    //1.Metodo para agregar reproducciones al stack
    public void agregarReproducciones(int... nuevasReproducciones) {
        for (int reproduccion : nuevasReproducciones) {
            this.reproducciones.add(reproduccion);
        }
    }

    //1.Metodo para obtener como stack
    public Stack<Integer> getReproduccionesAsStack() {
        Stack<Integer> stack = new Stack<>();
        stack.addAll(reproducciones);
        return stack;
    }

    //5.Metodo que recibe function <T,R>
    public void verTotalReproducciones(Function<Artista, Integer> funcion) {
        int total = funcion.apply(this);
        System.out.println(nombre + " llamó a verTotalReproducciones(): " + total + " millones de reproducciones");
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

    public List<Integer> getReproducciones() { return reproducciones; }
    public void setReproducciones(List<Integer> reproducciones) { this.reproducciones = reproducciones; }

    public Productor getProductor() { return productor; }
    public void setProductor(Productor productor) { this.productor = productor; }

    @Override
    public String toString() {
        return "Artista{" +
                "nombre='" + nombre + '\'' +
                ", tipo=" + tipo.getDisplayName() +
                ", genero=" + genero.getDisplayName() +
                ", reproducciones=" + reproducciones.size() +
                '}';
    }
}