package com.proyectoWeb.proyectoWeb1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.proyectoWeb.proyectoWeb1.dtos.AlumnoDto;
import com.proyectoWeb.proyectoWeb1.services.AlumnoService;

@Controller 
@RequestMapping ("/alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }
    
    @GetMapping ("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("alumnoDto", new AlumnoDto());

         return "alumnos/formulario";
    }

    @PostMapping
    public String guardarAlumno(@ModelAttribute("alumnoDto") AlumnoDto dto, Model model) {
        try {

            alumnoService.guardarAlumno(dto);
            return "ok";

        } catch(IllegalArgumentException e){

            model.addAttribute("mensajeError", e.getMessage());
            return "alumnos/formulario";

        }catch (RuntimeException e) {

            model.addAttribute("mensajeError","Algo ha salido mal. Revisa los datos e inténtalo de nuevo.");
            return "alumnos/formulario";
        }  
    }
}
