package com.ejercicio.practico1.repository;

import com.ejercicio.practico1.domain.Queja;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuejaRepository extends JpaRepository<Queja, Long> {
}
