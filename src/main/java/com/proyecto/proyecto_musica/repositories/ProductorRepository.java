package com.proyecto.proyecto_musica.repositories;

import com.proyecto.proyecto_musica.models.Productor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Long> {
    List<Productor> findByGenero(String genero);
}