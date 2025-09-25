package com.registro.usuarios.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.registro.usuarios.modelo.Usuario;
import com.registro.usuarios.servicio.UsuarioServicio;

@Controller
public class DatosControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping("/mis-datos")
    public String verMisDatos(Model modelo) {
        // Obtener el email del usuario autenticado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        // Buscar en la base de datos por email
        Usuario usuario = usuarioServicio.buscarPorEmail(email);

        // Generar máscara de asteriscos según la longitud de la contraseña encriptada
        String passwordMask = "*".repeat(usuario.getPassword().length());

        // Pasar el usuario y la máscara a la vista
        modelo.addAttribute("usuario", usuario);
        modelo.addAttribute("passwordMask", passwordMask);

        // Nombre del template: src/main/resources/templates/mis-datos.html
        return "mis-datos";
    }
}
