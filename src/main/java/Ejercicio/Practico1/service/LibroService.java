package com.ejercicio.practico1.service;

import com.ejercicio.practico1.domain.Libro;
import java.util.List;

public interface LibroService {
    List<Libro> listarTodos();
    Libro guardar(Libro libro);
    Libro buscarPorId(Long id);
    void eliminar(Long id);
}
