package com.proyecto.proyecto_musica.controllers;

import com.proyecto.proyecto_musica.models.Artista;
import com.proyecto.proyecto_musica.enums.GeneroMusical;
import com.proyecto.proyecto_musica.enums.TipoArtista;
import com.proyecto.proyecto_musica.services.ArtistaService;
import com.proyecto.proyecto_musica.services.ProductorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;
    private final ProductorService productorService;

    public ArtistaController(ArtistaService artistaService, ProductorService productorService) {
        this.artistaService = artistaService;
        this.productorService = productorService;
    }

    @GetMapping
    public String listarArtistas(Model model) {
        //2.Demostrar ListIterator
        artistaService.demostrarListIterator();

        //3.Programación funcional con Deque
        List<String> artistasRock = artistaService.obtenerArtistasPorGenero(GeneroMusical.ROCK);
        model.addAttribute("artistasRock", artistasRock);

        //4.Interface Function<T,R>
        artistaService.demostrarFuncionConFunction();
        //4.para la pagina
        Map<String, Integer> totalesReproducciones = artistaService.obtenerTotalesReproduccionesWeb();
        model.addAttribute("totalesReproducciones", totalesReproducciones);

        //5. metodo en artista que recibe function
        artistaService.demostrarPunto5Completo();
        //5. para la pagina
        List<String> demoPunto5 = artistaService.obtenerDemoPunto5Web();
        model.addAttribute("demoPunto5", demoPunto5);


        List<Artista> artistas = artistaService.findAll();
        model.addAttribute("artistas", artistas);
        model.addAttribute("generos", GeneroMusical.values());
        model.addAttribute("tipos", TipoArtista.values());

        return "artistas";
    }

    @GetMapping("/genero/{genero}")
    public String artistasPorGenero(@PathVariable String genero, Model model) {
        GeneroMusical generoEnum = GeneroMusical.valueOf(genero.toUpperCase());
        List<Artista> artistas = artistaService.findByGenero(generoEnum);

        model.addAttribute("artistas", artistas);
        model.addAttribute("generoSeleccionado", generoEnum.getDisplayName());
        model.addAttribute("generos", GeneroMusical.values());

        return "artistas";
    }

}
