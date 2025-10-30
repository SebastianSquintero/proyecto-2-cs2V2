package com.proyecto.proyecto_musica.repositories;

import com.proyecto.proyecto_musica.models.Artista;
import com.proyecto.proyecto_musica.enums.GeneroMusical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Long> {

    List<Artista> findByGenero(GeneroMusical genero);
    List<Artista> findByTipo(String tipo);
    List<Artista> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT a FROM Artista a WHERE SIZE(a.reproducciones) > 0")
    List<Artista> findArtistasConReproducciones();
}