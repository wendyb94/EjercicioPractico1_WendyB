package com.ejercicio.practico1.repository;

import com.ejercicio.practico1.domain.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {
}
