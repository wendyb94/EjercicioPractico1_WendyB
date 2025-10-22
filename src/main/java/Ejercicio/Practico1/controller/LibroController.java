package com.ejercicio.practico1.controllers;

import com.ejercicio.practico1.domain.Libro;
import com.ejercicio.practico1.repository.LibroRepository;
import com.ejercicio.practico1.repository.CategoriaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/libros")
public class LibroController {

    private final LibroRepository libroRepository;
    private final CategoriaRepository categoriaRepository;

    public LibroController(LibroRepository libroRepository, CategoriaRepository categoriaRepository) {
        this.libroRepository = libroRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public String listarLibros(Model model) {
        model.addAttribute("libros", libroRepository.findAll());
        return "libros";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "formulario_libro";
    }

    @PostMapping("/guardar")
public String guardarLibro(@ModelAttribute Libro libro) {
    libroRepository.save(libro);
    return "redirect:/libros";
}


    @GetMapping("/editar/{id}")
    public String editarLibro(@PathVariable Long id, Model model) {
        Libro libro = libroRepository.findById(id).orElseThrow();
        model.addAttribute("libro", libro);
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "formulario_libro";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroRepository.deleteById(id);
        return "redirect:/libros";
    }
}
