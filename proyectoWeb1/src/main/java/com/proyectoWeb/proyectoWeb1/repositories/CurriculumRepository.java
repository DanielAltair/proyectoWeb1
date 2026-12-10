package com.proyectoWeb.proyectoWeb1.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoWeb.proyectoWeb1.entities.Curriculum;

public interface CurriculumRepository
        extends JpaRepository<Curriculum, Long> {
Optional<Curriculum> findByDniNie(String dniNie);
}