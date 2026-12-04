package com.proyectoWeb.proyectoWeb1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoWeb.proyectoWeb1.entities.Curriculum;

public interface CurriculumRepository
        extends JpaRepository<Curriculum, Long> {
        boolean existsByDniNie(String dniNie);
}