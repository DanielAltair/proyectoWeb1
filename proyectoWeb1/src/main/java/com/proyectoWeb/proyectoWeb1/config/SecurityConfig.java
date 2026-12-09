package com.proyectoWeb.proyectoWeb1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// Indica que esta clase contiene configuración de Spring.
@Configuration 
public class SecurityConfig {
    
    // Registra el codificador para que Spring pueda usarlo al guardar y comprobar contraseñas.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Define las reglas de acceso y el funcionamiento del login.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Decide qué rutas son públicas y cuáles requieren iniciar sesión.
        http.authorizeHttpRequests(autorizacion -> autorizacion
            // Deja públicos el login y sus archivos CSS y JavaScript.
                .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                // Exige iniciar sesión para acceder a las demás rutas.
                .anyRequest().authenticated()
            )
            // Configura el inicio de sesión con nuestro login.html.
            .formLogin(formulario -> formulario
                // Dirección de la página propia que mostraremos.
                .loginPage("/login")
                // Dirección a la que el formulario enviará los datos.
                // Spring Security procesa el POST, no hace falta un método @PostMapping para comprobar la contraseña.
                .loginProcessingUrl("/login")
                .usernameParameter("usuario")
                .passwordParameter("contrasena")
                // Dirección a la que irá si el login es correcto.
                .defaultSuccessUrl("/curriculum", true)
                // Dirección a la que volverá si el login falla.
                .failureUrl("/login?error")
                // Permite que cualquiera llegue al formulario de login.
                .permitAll()
            // Configura si la aplicación puede mostrarse dentro de un iframe.
            ).headers(cabeceras -> cabeceras.frameOptions(opciones -> opciones.sameOrigin()));
            
        // Construye y devuelve las reglas de seguridad.
        return http.build();
    }
}
