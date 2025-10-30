package com.proyecto.proyecto_musica.config;

import com.proyecto.proyecto_musica.models.Artista;
import com.proyecto.proyecto_musica.models.Productor;
import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import com.proyecto.proyecto_musica.repositories.ArtistaRepository;
import com.proyecto.proyecto_musica.repositories.ProductorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductorRepository productorRepository;
    private final ArtistaRepository artistaRepository;

    public DataLoader(ProductorRepository productorRepository, ArtistaRepository artistaRepository) {
        this.productorRepository = productorRepository;
        this.artistaRepository = artistaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verificar si ya existen datos:
        if (artistaRepository.count() == 0) {
            System.out.println("=== CARGANDO DATOS DE PRUEBA ===");

            //Mas reproductores:
            Productor productorPop = new Productor("Sky Rompiendo", TipoArtista.PROFESIONAL, GeneroMusical.POP);
            productorPop = productorRepository.save(productorPop);

            Productor productorReggaeton = new Productor("Tainy", TipoArtista.PROFESIONAL, GeneroMusical.REGGAETON);
            productorReggaeton = productorRepository.save(productorReggaeton);

            Productor productorRock = new Productor("Rick Rubin", TipoArtista.PROFESIONAL, GeneroMusical.ROCK);
            productorRock = productorRepository.save(productorRock);

            Productor productorRap = new Productor("Metro Boomin", TipoArtista.PROFESIONAL, GeneroMusical.RAP);
            productorRap = productorRepository.save(productorRap);

            //1.Los 5 artistas de un mismo genero y tipo (pop, independiente):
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

            //Artistas de reggaeton:
            Artista artista6 = new Artista("Bad Bunny", TipoArtista.PROFESIONAL, GeneroMusical.REGGAETON);
            artista6.agregarReproducciones(300, 280, 320, 290, 310);
            artista6.setProductor(productorReggaeton);

            Artista artista7 = new Artista("Ozuna", TipoArtista.PROFESIONAL, GeneroMusical.REGGAETON);
            artista7.agregarReproducciones(250, 270, 230, 260, 240);
            artista7.setProductor(productorReggaeton);

            Artista artista8 = new Artista("Rauw Alejandro", TipoArtista.SEMIPROFESIONAL, GeneroMusical.REGGAETON);
            artista8.agregarReproducciones(200, 220, 210, 230, 240);
            artista8.setProductor(productorReggaeton);

            //Artistas de rock:
            Artista artista9 = new Artista("Maneskin", TipoArtista.PROFESIONAL, GeneroMusical.ROCK);
            artista9.agregarReproducciones(180, 200, 190, 210, 220);
            artista9.setProductor(productorRock);

            Artista artista10 = new Artista("Metallica", TipoArtista.PROFESIONAL, GeneroMusical.ROCK);
            artista10.agregarReproducciones(500, 480, 520, 490, 510);
            artista10.setProductor(productorRock);

            //Artistas de rap:
            Artista artista11 = new Artista("Drake", TipoArtista.PROFESIONAL, GeneroMusical.RAP);
            artista11.agregarReproducciones(400, 380, 420, 390, 410);
            artista11.setProductor(productorRap);

            Artista artista12 = new Artista("Kanye West", TipoArtista.PROFESIONAL, GeneroMusical.RAP);
            artista12.agregarReproducciones(280, 300, 320, 290, 310);
            artista12.setProductor(productorRap);



            //Guardar los artistas:
            artistaRepository.save(artista1);
            artistaRepository.save(artista2);
            artistaRepository.save(artista3);
            artistaRepository.save(artista4);
            artistaRepository.save(artista5);
            artistaRepository.save(artista6);
            artistaRepository.save(artista7);
            artistaRepository.save(artista8);
            artistaRepository.save(artista9);
            artistaRepository.save(artista10);
            artistaRepository.save(artista11);
            artistaRepository.save(artista12);

            System.out.println(artistaRepository.count() + " artistas creados correctamente");
            System.out.println(productorRepository.count() + " productores creados");
            System.out.println("varios generos musicales cargados");

        } else {
            System.out.println("Los datos ya existen en la base de datos");
            System.out.println("Artistas en BD: " + artistaRepository.count());
            System.out.println("Productores en BD: " + productorRepository.count());
        }
    }
}