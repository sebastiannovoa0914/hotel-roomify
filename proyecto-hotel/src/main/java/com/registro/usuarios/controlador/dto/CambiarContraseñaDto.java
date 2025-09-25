package com.registro.usuarios.controlador.dto;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class CambiarContraseñaDto {

    @NotBlank(message = "La contraseña actual es obligatoria")
    private String contraseñaActual;

    @NotBlank(message = "La nueva contraseña es obligatoria")
    @Size(min = 6, message = "La nueva contraseña debe tener al menos 6 caracteres")
    private String nuevaContraseña;

    @NotBlank(message = "La confirmación de la nueva contraseña es obligatoria")
    private String confirmarContraseña;

    // ===== Getters y Setters =====
    public String getContraseñaActual() {
        return contraseñaActual;
    }

    public void setContraseñaActual(String contraseñaActual) {
        this.contraseñaActual = contraseñaActual;
    }

    public String getNuevaContraseña() {
        return nuevaContraseña;
    }

    public void setNuevaContraseña(String nuevaContraseña) {
        this.nuevaContraseña = nuevaContraseña;
    }

    public String getConfirmarContraseña() {
        return confirmarContraseña;
    }

    public void setConfirmarContraseña(String confirmarContraseña) {
        this.confirmarContraseña = confirmarContraseña;
    }
}
