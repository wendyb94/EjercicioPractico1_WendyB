package com.ejercicio.practico1.config;

import com.ejercicio.practico1.domain.Categoria;
import com.ejercicio.practico1.repository.CategoriaRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CategoriaConverter implements Converter<String, Categoria> {

    private final CategoriaRepository categoriaRepository;

    public CategoriaConverter(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Categoria convert(String id) {
        System.out.println("Convirtiendo ID de categoría: " + id);
        try {
            Long categoriaId = Long.parseLong(id);
            return categoriaRepository.findById(categoriaId).orElse(null);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
