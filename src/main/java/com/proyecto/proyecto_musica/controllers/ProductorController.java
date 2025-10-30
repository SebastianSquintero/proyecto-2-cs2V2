package com.proyecto.proyecto_musica.controllers;

import com.proyecto.proyecto_musica.models.Productor;
import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import com.proyecto.proyecto_musica.services.ProductorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/productores")
public class ProductorController {

    private final ProductorService productorService;

    public ProductorController(ProductorService productorService) {
        this.productorService = productorService;
    }

    @GetMapping
    public String listarProductores(Model model) {
        List<Productor> productores = productorService.findAll();

        //2.Demostrar Iterator con Deque:
        if (!productores.isEmpty()) {
            productorService.demostrarIteratorConDeque(productores.get(0).getId());
        }

        model.addAttribute("productores", productores);
        model.addAttribute("generos", GeneroMusical.values());
        model.addAttribute("tipos", TipoArtista.values());

        return "productores";
    }

    @PostMapping
    public String crearProductor(@ModelAttribute Productor productor) {
        productorService.save(productor);
        return "redirect:/productores";
    }
}