package mx.condominios.controllers;

import mx.condominios.repositories.RepositorioCuentas;

import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class AtributosNavegacion {
    private final RepositorioCuentas cuentas;

    public AtributosNavegacion(RepositorioCuentas cuentas) {
        this.cuentas = cuentas;
    }

    @ModelAttribute
    void navegacion(Authentication autenticacion, Model modelo) {
        boolean sesionIniciada = autenticacion != null;
        modelo.addAttribute("sesionIniciada", sesionIniciada);
        modelo.addAttribute("esAdministrador", sesionIniciada
                && autenticacion.getAuthorities().stream()
                        .anyMatch(autoridad -> autoridad.getAuthority().equals("ROLE_ADMINISTRADOR")));
        modelo.addAttribute("tieneFotoPerfil",
                sesionIniciada && cuentas.existsByCorreoAndFotoPerfilIsNotNull(autenticacion.getName()));
    }
}
