package com.proyecto.proyecto_musica.services;

import com.proyecto.proyecto_musica.models.Artista;
import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.repositories.ArtistaRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ArtistaService {

    private final ArtistaRepository artistaRepository;

    public ArtistaService(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    //2.ListIterator con Stack
    public void demostrarListIterator() {
        List<Artista> artistas = artistaRepository.findAll();
        Stack<Artista> artistasStack = new Stack<>();
        artistasStack.addAll(artistas);

        System.out.println("=== ListIterator con Stack ===");
        ListIterator<Artista> listIterator = artistasStack.listIterator();
        while (listIterator.hasNext()) {
            Artista artista = listIterator.next();
            System.out.println(" Artista: " + artista.getNombre() +
                    " | Tipo: " + artista.getTipo().getDisplayName() +
                    " | Género: " + artista.getGenero().getDisplayName());
        }
    }

    //3.Programación funcional con Deque
    public List<String> obtenerArtistasPorGenero(GeneroMusical genero) {
        List<Artista> artistas = artistaRepository.findAll();
        Deque<Artista> dequeArtistas = new ArrayDeque<>(artistas);

        return dequeArtistas.stream()
                .filter(artista -> artista.getGenero() == genero)
                .map(Artista::getNombre)
                .collect(Collectors.toList());
    }

    //4.Interface Function<T,R>:
    public Function<Artista, Integer> crearFuncionSumarReproducciones() {
        return artista -> {
            int total = 0;
            //4.verificar si tiene reproducciones:
            if (artista.getReproducciones() != null && !artista.getReproducciones().isEmpty()) {
                for (int reproduccion : artista.getReproducciones()) {
                    total += reproduccion;
                }
            }
            return total;
        };
    }

    //4.Interface Function<T,R>
    public void demostrarFuncionConFunction() {
        List<Artista> artistas = artistaRepository.findAll();
        Function<Artista, Integer> funcionReproducciones = crearFuncionSumarReproducciones();

        System.out.println("=== Interface Function<T,R> ===");

        for (Artista artista : artistas) {
            int totalReproducciones = funcionReproducciones.apply(artista);
            System.out.println(artista.getNombre() + " - Total reproducciones: " + totalReproducciones + " millones");
        }
    }

    //5. hacer que un artista llame al metodo:
    public void demostrarPunto5Completo() {
        List<Artista> artistas = artistaRepository.findAll();
        //5. usar la funcion del 4 punto
        Function<Artista, Integer> funcionReproducciones = crearFuncionSumarReproducciones();

        System.out.println("=== Método verTotalReproducciones ===");
        if (!artistas.isEmpty()) {
            //5.shakira llama al metodo:
            System.out.println("Shakira llamando a verTotalReproducciones:");
            artistas.get(0).verTotalReproducciones(funcionReproducciones);

            //5. maluma llama al metodo:
            if (artistas.size() > 1) {
                System.out.println("Maluma llamando a verTotalReproducciones:");
                artistas.get(1).verTotalReproducciones(funcionReproducciones);
            }

            //5. artista de rock llama al metodo:
            Optional<Artista> artistaRock = artistas.stream()
                    .filter(a -> a.getGenero() == GeneroMusical.ROCK)
                    .findFirst();

            if (artistaRock.isPresent()) {
                System.out.println(artistaRock.get().getNombre() + " llamando a verTotalReproducciones:");
                artistaRock.get().verTotalReproducciones(funcionReproducciones);
            }
        }
    }

    //4.para la pagina
    public Map<String, Integer> obtenerTotalesReproduccionesWeb() {
        List<Artista> artistas = artistaRepository.findAll();
        Function<Artista, Integer> funcionReproducciones = crearFuncionSumarReproducciones();

        Map<String, Integer> totales = new LinkedHashMap<>();
        for (Artista artista : artistas) {
            int total = funcionReproducciones.apply(artista);
            totales.put(artista.getNombre(), total);
        }
        return totales;
    }

    //5. para la pagina
    public List<String> obtenerDemoPunto5Web() {
        List<Artista> artistas = artistaRepository.findAll();
        Function<Artista, Integer> funcionReproducciones = crearFuncionSumarReproducciones();

        List<String> demostraciones = new ArrayList<>();
        if (!artistas.isEmpty()) {

            Artista shakira = artistas.get(0);
            int totalShakira = funcionReproducciones.apply(shakira);
            demostraciones.add(shakira.getNombre() + " llamó a verTotalReproducciones(): " + totalShakira + " millones");

            if (artistas.size() > 1) {
                Artista maluma = artistas.get(1);
                int totalMaluma = funcionReproducciones.apply(maluma);
                demostraciones.add(maluma.getNombre() + " llamó a verTotalReproducciones(): " + totalMaluma + " millones");
            }

            // Agregar un artista de rock
            Optional<Artista> artistaRock = artistas.stream()
                    .filter(a -> a.getGenero() == GeneroMusical.ROCK)
                    .findFirst();
            if (artistaRock.isPresent()) {
                int totalRock = funcionReproducciones.apply(artistaRock.get());
                demostraciones.add(artistaRock.get().getNombre() + " llamó a verTotalReproducciones(): " + totalRock + " millones");
            }
        }
        return demostraciones;
    }
    // Métodos CRUD
    public List<Artista> findAll() {
        return artistaRepository.findAll();
    }

    public Optional<Artista> findById(Long id) {
        return artistaRepository.findById(id);
    }

    public Artista save(Artista artista) {
        return artistaRepository.save(artista);
    }

    public void deleteById(Long id) {
        artistaRepository.deleteById(id);
    }

    public List<Artista> findByGenero(GeneroMusical genero) {
        return artistaRepository.findByGenero(genero);
    }
}