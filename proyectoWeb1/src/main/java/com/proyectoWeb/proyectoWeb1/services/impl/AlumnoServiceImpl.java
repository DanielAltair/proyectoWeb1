package com.proyectoWeb.proyectoWeb1.services.impl;


import java.sql.Timestamp;

import org.springframework.stereotype.Service;

import com.proyectoWeb.proyectoWeb1.dtos.AlumnoDto;
import com.proyectoWeb.proyectoWeb1.entities.Alumno;
import com.proyectoWeb.proyectoWeb1.repositories.AlumnoRepository;
import com.proyectoWeb.proyectoWeb1.services.AlumnoService;
import com.proyectoWeb.proyectoWeb1.utilidades.Validaciones;

@Service 
public class AlumnoServiceImpl implements AlumnoService{
    private final AlumnoRepository alumnoRepository;


    public AlumnoServiceImpl(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @Override
    public void guardarAlumno(AlumnoDto dto) {

        if(!Validaciones.validacionDni(dto.getDni())){
            throw new IllegalArgumentException("DNI/NIF no válido");
        }

       Alumno alumno = new Alumno();

        Timestamp fechaNacimiento = Timestamp.valueOf(dto.getFechaNacimiento().atStartOfDay());

       alumno.setNombre(dto.getNombre());
       alumno.setApellido1(dto.getApellido1());
       alumno.setApellido2(dto.getApellido2());
       alumno.setFechaNacimiento(fechaNacimiento);
       alumno.setDni(dto.getDni());

       alumnoRepository.save(alumno);
    }
    
}
