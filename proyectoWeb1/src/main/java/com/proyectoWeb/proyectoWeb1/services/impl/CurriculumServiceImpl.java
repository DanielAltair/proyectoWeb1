package com.proyectoWeb.proyectoWeb1.services.impl;

import java.sql.Timestamp;

import org.springframework.stereotype.Service;

import com.proyectoWeb.proyectoWeb1.dtos.CurriculumRequestDto;
import com.proyectoWeb.proyectoWeb1.entities.Curriculum;
import com.proyectoWeb.proyectoWeb1.repositories.CurriculumRepository;
import com.proyectoWeb.proyectoWeb1.services.CurriculumService;
import com.proyectoWeb.proyectoWeb1.utilidades.Validaciones;

@Service
public class CurriculumServiceImpl implements CurriculumService {

    private final CurriculumRepository curriculumRepository;

    public CurriculumServiceImpl(CurriculumRepository curriculumRepository) {
        this.curriculumRepository = curriculumRepository;
    }

    @Override
    public void guardarCurriculum(CurriculumRequestDto dto) {
        String dniNie = dto.getDniNie();

        if (curriculumRepository.existsByDniNie(dto.getDniNie())) {
            throw new IllegalArgumentException("Ya existe un CV con ese DNI/NIE.");
        }

        if (!Validaciones.validacionDni(dniNie)
                && !Validaciones.validacionNie(dniNie)) {
            throw new IllegalArgumentException("DNI o NIE no válido");
        }

        Curriculum curriculum = new Curriculum();

        curriculum.setNombreCompleto(dto.getNombreCompleto());
        curriculum.setEmail(dto.getEmail());
        curriculum.setTelefono(dto.getTelefono());
        curriculum.setCiudad(dto.getCiudad());
        curriculum.setDniNie(dniNie);

        Timestamp fechaNacimiento = Timestamp.valueOf(dto.getFechaNacimiento().atStartOfDay());
        curriculum.setFechaNacimiento(fechaNacimiento);

        curriculum.setPerfilProfesional(dto.getPerfilProfesional());
        curriculum.setFormacion(dto.getFormacion());
        curriculum.setExperiencias(dto.getExperiencias());
        curriculum.setCompetencias(dto.getCompetencias());
        curriculum.setAptitudes(dto.getAptitudes());
        curriculum.setIdiomas(dto.getIdiomas());

        curriculumRepository.save(curriculum);
    }
}