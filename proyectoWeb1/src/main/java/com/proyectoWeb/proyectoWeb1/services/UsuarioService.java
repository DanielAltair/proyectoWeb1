package com.proyectoWeb.proyectoWeb1.services;

import java.util.Optional;

import com.proyectoWeb.proyectoWeb1.entities.Usuario;

public interface UsuarioService {
    Optional<Usuario> buscarPorUsuario(String usuario);
    void guardarUsuario(String usuario, String contrasena);
}
