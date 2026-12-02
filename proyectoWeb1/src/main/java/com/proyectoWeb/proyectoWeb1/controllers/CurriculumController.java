package com.proyectoWeb.proyectoWeb1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/curriculum")
public class CurriculumController {

    @GetMapping
    public String mostrarCurriculum() {
        return "curriculum/CV";
    }

    @GetMapping("/popups/datos-personales")
        public String mostrarDatosPersonales() {
        return "curriculum/popups/datos-personales";
    }
}