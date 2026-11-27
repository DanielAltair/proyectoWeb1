package com.proyectoWeb.proyectoWeb1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectoWeb.proyectoWeb1.entities.Alumno;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    
}
