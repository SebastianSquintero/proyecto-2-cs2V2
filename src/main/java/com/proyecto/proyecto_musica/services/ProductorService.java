package com.proyecto.proyecto_musica.services;

import com.proyecto.proyecto_musica.models.Artista;
import com.proyecto.proyecto_musica.models.Productor;
import com.proyecto.proyecto_musica.repositories.ProductorRepository;
import org.springframework.stereotype.Service;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
public class ProductorService {

    private final ProductorRepository productorRepository;

    public ProductorService(ProductorRepository productorRepository) {
        this.productorRepository = productorRepository;
    }

    //2.Iterator con deque del productor:
    public void demostrarIteratorConDeque(Long productorId) {
        Optional<Productor> productorOpt = productorRepository.findById(productorId);
        if (productorOpt.isPresent()) {
            Productor productor = productorOpt.get();

            System.out.println("=== Iterator con Deque del Productor ===");
            //2.Iterator con deque usando iterator():
            Iterator<Artista> iterator = productor.getArtistasAsDeque().iterator();
            while (iterator.hasNext()) {
                Artista artista = iterator.next();
                //2.Nombre, tipo, genero:
                System.out.println(" Artista: " + artista.getNombre() +
                        " | Tipo: " + artista.getTipo().getDisplayName() +
                        " | Género: " + artista.getGenero().getDisplayName());
            }
        }
    }

    // Métodos CRUD
    public List<Productor> findAll() {
        return productorRepository.findAll();
    }

    public Optional<Productor> findById(Long id) {
        return productorRepository.findById(id);
    }

    public Productor save(Productor productor) {
        return productorRepository.save(productor);
    }

    public void deleteById(Long id) {
        productorRepository.deleteById(id);
    }
}