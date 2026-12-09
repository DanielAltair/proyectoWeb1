package com.proyectoWeb.proyectoWeb1.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.proyectoWeb.proyectoWeb1.services.UsuarioService;

// Hace que Spring encuentre y gestione esta clase.
@Component
// Permite ejecutar el método run al arrancar la aplicación.
public class UsuarioInicializador implements CommandLineRunner {

    // Servicio que permite buscar y guardar usuarios.
    private final UsuarioService usuarioService;

    // Spring proporciona automáticamente el servicio al crear esta clase.
    public UsuarioInicializador(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Spring ejecuta este método al iniciar la aplicación.
    @Override
    public void run(String... args) {
        // Credenciales que se usarán para iniciar sesión.
        String nombreUsuario = "daniel";
        String contrasena = "1234";

        // Comprueba si el usuario ya está guardado en la base de datos.
        if (usuarioService.buscarPorUsuario(nombreUsuario).isEmpty()) {
            // Si no existe, lo guarda.
            // El servicio codifica la contraseña antes de guardarla en MySQL.
            usuarioService.guardarUsuario(nombreUsuario, contrasena);
        }
    }
}