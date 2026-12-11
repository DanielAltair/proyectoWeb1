package com.proyectoWeb.proyectoWeb1.controllers;

import java.io.ByteArrayOutputStream;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lowagie.text.DocumentException;
import com.proyectoWeb.proyectoWeb1.dtos.CurriculumRequestDto;
import com.proyectoWeb.proyectoWeb1.services.CurriculumService;
import com.proyectoWeb.proyectoWeb1.utilidades.GeneradorPdf;

@Controller
@RequestMapping("/curriculum")
public class CurriculumController {
    private final CurriculumService curriculumService;

    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;
    }

    @GetMapping
    public String mostrarCurriculum(Model model) {
        model.addAttribute("curriculumRequestDto", new CurriculumRequestDto());
        return "curriculum/CV";
    }

    @PostMapping("/guardar")
    public String guardarCurriculum(@ModelAttribute("curriculumRequestDto") CurriculumRequestDto dto, Model model) {
        try {
            curriculumService.guardarCurriculum(dto);
             model.addAttribute("mensajeOk", "CV guardado correctamente.");
        } catch (IllegalArgumentException e) {
             model.addAttribute("mensajeError", e.getMessage());
        } catch (RuntimeException e) {
            model.addAttribute("mensajeError", "No se pudo guardar el CV. Revisa los datos e inténtalo de nuevo.");
        }
            return "curriculum/CV";
    }

    @GetMapping("/popups/datos-personales")
        public String mostrarDatosPersonales() {
        return "curriculum/popups/datos-personales";
    }

    @GetMapping("/popups/perfil-profesional")
        public String mostrarPerfilProfesional() {
        return "curriculum/popups/perfil-profesional";
    }

    @GetMapping("/popups/formacion")
        public String mostrarFormacion() {
        return "curriculum/popups/formacion";
    }

    @GetMapping("/popups/experiencias")
        public String mostrarExperiencias() {
        return "curriculum/popups/experiencias";
    }

    @GetMapping("/popups/competencias")
        public String mostrarPopupCompetencias() {
        return "curriculum/popups/competencias";
    }

    @GetMapping("/popups/aptitudes")
        public String mostrarPopupAptitudes() {
        return "curriculum/popups/aptitudes";
    }

    @GetMapping("/popups/idiomas")
        public String mostrarPopupIdiomas() {
        return "curriculum/popups/idiomas";
    }

    /**
     * Indica que este método se ejecutará al acceder a /curriculum/descargar/pdf
     * @autor Daniel
     * @return
     */
    @GetMapping("/descargar/pdf")
    public ResponseEntity<byte[]> descargarCurriculumPdf(@ModelAttribute CurriculumRequestDto dto) {
       
        try {
            // Creamos un espacio en memoria donde guardar temporalmente el PDF.
            ByteArrayOutputStream salida = new ByteArrayOutputStream();

            // Creamos un objeto de nuestra clase encargada de generar PDF.
            GeneradorPdf generador = new GeneradorPdf();
            // Generamos el PDF con el contenido indicado.
            generador.generarPdf(salida, "Mi curriculum");
            // Devolvemos el PDF al navegador para que lo descargue.
            return ResponseEntity.ok()
                // Indicamos el nombre que tendrá el archivo descargado.
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=curriculum.pdf")
                // Indicamos que el tipo de archivo es PDF.
                .contentType(MediaType.APPLICATION_PDF)
                // Convertimos el contenido del PDF en bytes y lo enviamos.
                .body(salida.toByteArray());

        } catch (DocumentException e) {
        // Si ocurre un error al generar el PDF, devolvemos un error HTTP 500.
        return ResponseEntity.internalServerError().build();

        }
    }
}