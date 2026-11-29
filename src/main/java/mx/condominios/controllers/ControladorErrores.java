package mx.condominios.controllers;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class ControladorErrores {
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String archivoDemasiadoGrande(RedirectAttributes mensajes) {
        mensajes.addFlashAttribute("error", "La foto debe tener un tamaño máximo de 2 MB.");
        return "redirect:/registro";
    }
}
