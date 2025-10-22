package com.ejercicio.practico1.controllers;

import com.ejercicio.practico1.domain.Queja;
import com.ejercicio.practico1.repository.QuejaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quejas")
public class QuejaController {

    private final QuejaRepository quejaRepository;

    public QuejaController(QuejaRepository quejaRepository) {
        this.quejaRepository = quejaRepository;
    }

    @GetMapping
    public String mostrarFormulario(Model model) {
        model.addAttribute("queja", new Queja());
        return "quejas";
    }

    @PostMapping("/enviar")
public String enviarQueja(@ModelAttribute Queja queja) {
    queja.setTratado(false);
    quejaRepository.save(queja);
    return "confirmacion_queja";
}
}
