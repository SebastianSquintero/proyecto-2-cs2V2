package com.proyecto.proyecto_musica.models;

import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.function.Function;

@Entity
@Table(name = "artistas")
public class Artista {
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

    //1.Stack de reproducciones:
    @ElementCollection
    @CollectionTable(name = "artista_reproducciones", joinColumns = @JoinColumn(name = "artista_id"))
    @Column(name = "reproducciones")
    private List<Integer> reproducciones = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productor_id")
    private Productor productor;

    //1.Constructor vacio:
    public Artista() {}

    //1.Constructor parametros:
    public Artista(String nombre, TipoArtista tipo, GeneroMusical genero) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.genero = genero;
    }

    //1.Metodo para agregar reproducciones al stack:
    public void agregarReproducciones(int... nuevasReproducciones) {
        for (int reproduccion : nuevasReproducciones) {
            this.reproducciones.add(reproduccion);
        }
    }

    //1.Metodo para obtener como stack:
    public Stack<Integer> getReproduccionesAsStack() {
        Stack<Integer> stack = new Stack<>();
        stack.addAll(reproducciones);
        return stack;
    }

    //5. metodo que recibe function <T,R>:
    public void verTotalReproducciones(Function<Artista, Integer> funcion) {
        //5.recibe la funcion del punto 4 como parametro:
        int total = funcion.apply(this);
        //5.Muestra el total del artista al que llama el metodo:
        System.out.println("Total de reproducciones de " + nombre + ": " + total + " millones");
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

    public List<Integer> getReproducciones() { return reproducciones; }
    public void setReproducciones(List<Integer> reproducciones) { this.reproducciones = reproducciones; }

    public Productor getProductor() { return productor; }
    public void setProductor(Productor productor) { this.productor = productor; }



    @Override
    public String toString() {
        return "Artista{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", tipo=" + tipo +
                ", genero=" + genero +
                ", reproducciones=" + reproducciones +
                '}';
    }
}