package com.proyectoWeb.proyectoWeb1.services.impl;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.proyectoWeb.proyectoWeb1.entities.Usuario;
import com.proyectoWeb.proyectoWeb1.repositories.UsuarioRepository;
import com.proyectoWeb.proyectoWeb1.services.UsuarioService;

@Service 
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

   

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Optional<Usuario> buscarPorUsuario(String usuario) {
        return usuarioRepository.findByUsuario(usuario);
    }

    @Override
    public void guardarUsuario(String usuario, String contrasena) {
        Usuario nuevoUsuario = new Usuario();

        nuevoUsuario.setUsuario(usuario);
        nuevoUsuario.setContrasena(passwordEncoder.encode(contrasena));

        usuarioRepository.save(nuevoUsuario);
    }
}
