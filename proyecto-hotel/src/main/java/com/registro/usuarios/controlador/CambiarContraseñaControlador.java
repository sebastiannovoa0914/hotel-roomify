package com.registro.usuarios.controlador;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.registro.usuarios.controlador.dto.CambiarContraseñaDto;
import com.registro.usuarios.modelo.Usuario;
import com.registro.usuarios.servicio.UsuarioServicio;

@Controller
public class CambiarContraseñaControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    /**
     * Muestra el formulario de cambio de contraseña
     */
    @GetMapping("/cliente/cambiar-password")
    public String mostrarFormulario(Model modelo) {
        modelo.addAttribute("cambio", new CambiarContraseñaDto());
        return "cambiar-password";
    }

    /**
     * Procesa el formulario de cambio de contraseña
     */
    @PostMapping("/cliente/cambiar-password")
    public String cambiarPassword(@Valid CambiarContraseñaDto cambio,
                                  BindingResult result,
                                  Model modelo) {

        // Validación de campos vacíos o longitudes
        if (result.hasErrors()) {
            return "cambiar-password";
        }

        // Usuario autenticado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioServicio.buscarPorEmail(auth.getName());

        // Validar contraseña actual
        if (!passwordEncoder.matches(cambio.getContraseñaActual(), usuario.getPassword())) {
            modelo.addAttribute("error", "La contraseña actual no es correcta");
            return "cambiar-password";
        }

        // Validar coincidencia de nueva contraseña y confirmación
        if (!cambio.getNuevaContraseña().equals(cambio.getConfirmarContraseña())) {
            modelo.addAttribute("error", "La nueva contraseña y la confirmación no coinciden");
            return "cambiar-password";
        }

        // Guardar nueva contraseña encriptada
        usuario.setPassword(passwordEncoder.encode(cambio.getNuevaContraseña()));
        usuarioServicio.guardar(usuario);

        // Mensaje de éxito y redirección a la vista de datos
        modelo.addAttribute("exito", "Contraseña cambiada correctamente");
        return "redirect:/mis-datos";
        // Si prefieres quedarse en la misma página:
        // return "cambiar-password";
    }
}

