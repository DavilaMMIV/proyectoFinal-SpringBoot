package mx.condominios.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.junit.jupiter.api.Test;

class PruebasValidadorFotoPerfil {
    @Test
    void aceptaImagenPngValida() throws IOException {
        assertEquals("image/png", ValidadorFotoPerfil.validar(imagen("png")));
    }

    @Test
    void aceptaImagenJpegValida() throws IOException {
        assertEquals("image/jpeg", ValidadorFotoPerfil.validar(imagen("jpeg")));
    }

    @Test
    void rechazaArchivoQueNoEsImagen() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidadorFotoPerfil.validar("no es una imagen".getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    }

    @Test
    void rechazaImagenMayorAlLimite() {
        assertThrows(IllegalArgumentException.class,
                () -> ValidadorFotoPerfil.validar(new byte[ValidadorFotoPerfil.TAMANO_MAXIMO + 1]));
    }

    private byte[] imagen(String formato) throws IOException {
        BufferedImage imagen = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        ImageIO.write(imagen, formato, salida);
        return salida.toByteArray();
    }
}
