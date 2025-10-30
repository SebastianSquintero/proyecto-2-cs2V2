package com.proyecto.proyecto_musica.config;

import com.proyecto.proyecto_musica.models.Artista;
import com.proyecto.proyecto_musica.models.Productor;
import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class DataLoader implements CommandLineRunner {

    private List<Artista> artistas = new ArrayList<>();
    private List<Productor> productores = new ArrayList<>();
    private Stack<Artista> artistasStack = new Stack<>();

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Iniciando los 5 puntos:");
        System.out.println("============================================\n");

        ejecutarTodosLosPuntos();
    }

    public void ejecutarTodosLosPuntos() {
        cargarTodosLosDatos();
        punto1();
        punto2();
        punto3();
        punto4();
        punto5();

        System.out.println("\n¡Todo melo!");
    }

    private void cargarTodosLosDatos() {
        System.out.println("Cargando datos");
        System.out.println("=====================================\n");

        // Crear todos los productores:
        Productor productorPop = new Productor("Sky Rompiendo", TipoArtista.PROFESIONAL, GeneroMusical.POP);
        Productor productorReggaeton = new Productor("Tainy", TipoArtista.PROFESIONAL, GeneroMusical.REGGAETON);
        Productor productorRock = new Productor("Rick Rubin", TipoArtista.PROFESIONAL, GeneroMusical.ROCK);
        Productor productorRap = new Productor("Metro Boomin", TipoArtista.PROFESIONAL, GeneroMusical.RAP);

        productores.addAll(Arrays.asList(productorPop, productorReggaeton, productorRock, productorRap));

        //1. 5 artistas de un mismo género y tipo (POP, INDEPENDIENTE)
        Artista artista1 = new Artista("Shakira", TipoArtista.INDEPENDIENTE, GeneroMusical.POP);
        artista1.agregarReproducciones(150, 200, 180, 220, 190);
        artista1.setProductor(productorPop);

        Artista artista2 = new Artista("Maluma", TipoArtista.INDEPENDIENTE, GeneroMusical.POP);
        artista2.agregarReproducciones(120, 180, 160, 140, 200);
        artista2.setProductor(productorPop);

        Artista artista3 = new Artista("J Balvin", TipoArtista.INDEPENDIENTE, GeneroMusical.POP);
        artista3.agregarReproducciones(130, 170, 190, 210, 180);
        artista3.setProductor(productorPop);

        Artista artista4 = new Artista("Karol G", TipoArtista.INDEPENDIENTE, GeneroMusical.POP);
        artista4.agregarReproducciones(140, 160, 200, 180, 220);
        artista4.setProductor(productorPop);

        Artista artista5 = new Artista("Camilo", TipoArtista.INDEPENDIENTE, GeneroMusical.POP);
        artista5.agregarReproducciones(110, 150, 170, 190, 160);
        artista5.setProductor(productorPop);

        // Artistas de reggaeton
        Artista artista6 = new Artista("Bad Bunny", TipoArtista.PROFESIONAL, GeneroMusical.REGGAETON);
        artista6.agregarReproducciones(300, 280, 320, 290, 310);
        artista6.setProductor(productorReggaeton);

        Artista artista7 = new Artista("Ozuna", TipoArtista.PROFESIONAL, GeneroMusical.REGGAETON);
        artista7.agregarReproducciones(250, 270, 230, 260, 240);
        artista7.setProductor(productorReggaeton);

        Artista artista8 = new Artista("Rauw Alejandro", TipoArtista.SEMIPROFESIONAL, GeneroMusical.REGGAETON);
        artista8.agregarReproducciones(200, 220, 210, 230, 240);
        artista8.setProductor(productorReggaeton);

        // Artistas de rock
        Artista artista9 = new Artista("Maneskin", TipoArtista.PROFESIONAL, GeneroMusical.ROCK);
        artista9.agregarReproducciones(180, 200, 190, 210, 220);
        artista9.setProductor(productorRock);

        Artista artista10 = new Artista("Metallica", TipoArtista.PROFESIONAL, GeneroMusical.ROCK);
        artista10.agregarReproducciones(500, 480, 520, 490, 510);
        artista10.setProductor(productorRock);

        // Artistas de rap
        Artista artista11 = new Artista("Drake", TipoArtista.PROFESIONAL, GeneroMusical.RAP);
        artista11.agregarReproducciones(400, 380, 420, 390, 410);
        artista11.setProductor(productorRap);

        Artista artista12 = new Artista("Kanye West", TipoArtista.PROFESIONAL, GeneroMusical.RAP);
        artista12.agregarReproducciones(280, 300, 320, 290, 310);
        artista12.setProductor(productorRap);

        // Agregar todos los artistas a la lista general
        artistas.addAll(Arrays.asList(artista1, artista2, artista3, artista4, artista5,
                artista6, artista7, artista8, artista9, artista10,
                artista11, artista12));

        // Asociar artistas a sus productores
        productorPop.getArtistas().addAll(Arrays.asList(artista1, artista2, artista3, artista4, artista5));
        productorReggaeton.getArtistas().addAll(Arrays.asList(artista6, artista7, artista8));
        productorRock.getArtistas().addAll(Arrays.asList(artista9, artista10));
        productorRap.getArtistas().addAll(Arrays.asList(artista11, artista12));

        System.out.println("✓ " + artistas.size() + " artistas creados");
        System.out.println("✓ " + productores.size() + " productores creados");
        System.out.println("✓ Múltiples géneros musicales cargados\n");
    }

    //1.Enums y clases con Stack/Deque:
    private void punto1() {
        System.out.println("1.Enums y Clases con stack/deque");
        System.out.println("==========================================\n");

        //1.Crear Stack con los 5 artistas de POP:
        List<Artista> artistasPop = artistas.stream()
                .filter(a -> a.getGenero() == GeneroMusical.POP && a.getTipo() == TipoArtista.INDEPENDIENTE)
                .limit(5)
                .collect(Collectors.toList());

        artistasStack.addAll(artistasPop);
        System.out.println("Stack creado con 5 artistas de POP tipo INDEPENDIENTE:");
        System.out.println("✓ Stack creado con " + artistasStack.size() + " artistas");

        // Demostrar Stack de reproducciones
        System.out.println("\n Stack de reproducciones de " + artistasPop.get(0).getNombre() + ":");
        Stack<Integer> reproduccionesStack = artistasPop.get(0).getReproduccionesAsStack();
        System.out.println("Reproducciones: " + reproduccionesStack);
        System.out.println("Última reproducción (pop): " + reproduccionesStack.pop());
        System.out.println("Stack después del pop: " + reproduccionesStack);

        // Mostrar productores y sus artistas
        System.out.println("\n Productores y sus Artistas:");
        for (Productor productor : productores) {
            System.out.println(productor.getNombre() + " (" + productor.getGenero().getDisplayName() +
                    ") - " + productor.getArtistas().size() + " artistas");
            for (Artista artista : productor.getArtistas()) {
                System.out.println(artista.getNombre() + " - " + artista.getTipo().getDisplayName());
            }
        }

        System.out.println("\n 1:Listo \n");
    }

    //2.ListIterator e Iterator
    private void punto2() {
        System.out.println("2.ListIterator e Iterator");
        System.out.println("===================================\n");

        //2.ListIterator con Stack de artistas (los 5 de POP)
        System.out.println("ListIterator con Stack de artistas (5 de POP):");
        ListIterator<Artista> listIterator = artistasStack.listIterator();

        while (listIterator.hasNext()) {
            Artista artista = listIterator.next();
            System.out.println(artista.getNombre() +
                    " | Tipo: " + artista.getTipo().getDisplayName() +
                    " | Género: " + artista.getGenero().getDisplayName());
        }

        //2.Iterator con Deque de CADA productor
        System.out.println("\n Iterator con Deque de CADA productor:");
        for (Productor productor : productores) {
            System.out.println("\n  Productor: " + productor.getNombre() + " (" + productor.getGenero().getDisplayName() + ")");
            Iterator<Artista> iterator = productor.getArtistasAsDeque().iterator();

            while (iterator.hasNext()) {
                Artista artista = iterator.next();
                System.out.println(artista.getNombre() +
                        " | Tipo: " + artista.getTipo().getDisplayName() +
                        " | Género: " + artista.getGenero().getDisplayName());
            }
        }

        System.out.println("\n 2: Listo \n");
    }

    //3.Programación funcional con Streams
    private void punto3() {
        System.out.println("3.Programacion funcional con Streams");
        System.out.println("=============================================\n");

        //3.Convertir Stack a Deque
        Deque<Artista> dequeArtistas = new ArrayDeque<>(artistas); // Todos los artistas
        System.out.println("Stack convertido a Deque: " + dequeArtistas.size() + " artistas");

        //3.Programación funcional - artistas de ROCK
        System.out.println("\nArtistas de ROCK (usando Streams):");
        List<String> artistasRock = dequeArtistas.stream()
                .filter(artista -> artista.getGenero() == GeneroMusical.ROCK)
                .map(Artista::getNombre)
                .collect(Collectors.toList());

        artistasRock.forEach(nombre -> System.out.println("   - " + nombre));

        // Ejemplo adicional: artistas profesionales
        System.out.println("\n Artistas PROFESIONALES (usando Streams):");
        List<String> artistasProfesionales = dequeArtistas.stream()
                .filter(artista -> artista.getTipo() == TipoArtista.PROFESIONAL)
                .map(artista -> artista.getNombre() + " - " + artista.getGenero().getDisplayName())
                .collect(Collectors.toList());

        artistasProfesionales.forEach(artista -> System.out.println("   - " + artista));

        System.out.println("\n 3: listo \n");
    }

    //4.Interface Function<T,R>
    private void punto4() {
        System.out.println("4.Interface Function <T,R>");
        System.out.println("===================================\n");

        //4.Función que suma reproducciones
        Function<Artista, Integer> funcionSumarReproducciones = artista -> {
            int total = 0;
            if (artista.getReproducciones() != null && !artista.getReproducciones().isEmpty()) {
                for (int reproduccion : artista.getReproducciones()) {
                    total += reproduccion;
                }
            }
            return total;
        };

        System.out.println("Total de reproducciones por artista (usando Function<T,R>):");
        for (Artista artista : artistas) {
            int totalReproducciones = funcionSumarReproducciones.apply(artista);
            System.out.println(artista.getNombre() + " (" + artista.getGenero().getDisplayName() +
                    "): " + totalReproducciones + " millones de reproducciones");
        }

        System.out.println("\n 4: listo \n");
    }

    //5. metodo que recibe Function
    private void punto5() {
        System.out.println("5.Metodo que recibe function");
        System.out.println("=====================================\n");

        //4.Función que suma reproducciones (reutilizada):
        Function<Artista, Integer> funcionSumarReproducciones = artista -> {
            int total = 0;
            if (artista.getReproducciones() != null && !artista.getReproducciones().isEmpty()) {
                for (int reproduccion : artista.getReproducciones()) {
                    total += reproduccion;
                }
            }
            return total;
        };

        //5.artistas llamando al metodo verTotalReproducciones
        System.out.println("Artistas llamando a verTotalReproducciones():");

        // Artista de POP
        Artista shakira = artistas.get(0);
        shakira.verTotalReproducciones(funcionSumarReproducciones);

        // Artista de REGGAETON
        Artista badBunny = artistas.stream()
                .filter(a -> a.getGenero() == GeneroMusical.REGGAETON)
                .findFirst()
                .orElse(null);
        if (badBunny != null) {
            badBunny.verTotalReproducciones(funcionSumarReproducciones);
        }

        // Artista de ROCK
        Artista metallica = artistas.stream()
                .filter(a -> a.getGenero() == GeneroMusical.ROCK)
                .findFirst()
                .orElse(null);
        if (metallica != null) {
            metallica.verTotalReproducciones(funcionSumarReproducciones);
        }

        // Artista de RAP
        Artista drake = artistas.stream()
                .filter(a -> a.getGenero() == GeneroMusical.RAP)
                .findFirst()
                .orElse(null);
        if (drake != null) {
            drake.verTotalReproducciones(funcionSumarReproducciones);
        }

        System.out.println("\n 5: Listo \n");
    }
}