package mx.condominios.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

public final class ValidadorFotoPerfil {
    public static final int TAMANO_MAXIMO = 2 * 1024 * 1024;
    private static final int DIMENSION_MAXIMA = 2048;

    private ValidadorFotoPerfil() {
    }

    public static String validar(byte[] contenido) throws IOException {
        if (contenido == null || contenido.length == 0 || contenido.length > TAMANO_MAXIMO) {
            throw new IllegalArgumentException("La foto debe tener entre 1 byte y 2 MB.");
        }

        try (ImageInputStream entrada = ImageIO.createImageInputStream(new ByteArrayInputStream(contenido))) {
            if (entrada == null) {
                throw new IllegalArgumentException("El archivo no es una imagen PNG o JPEG válida.");
            }
            Iterator<ImageReader> lectores = ImageIO.getImageReaders(entrada);
            if (!lectores.hasNext()) {
                throw new IllegalArgumentException("El archivo no es una imagen PNG o JPEG válida.");
            }

            ImageReader lector = lectores.next();
            try {
                lector.setInput(entrada, true, true);
                String tipo = switch (lector.getFormatName().toLowerCase(Locale.ROOT)) {
                    case "png" -> "image/png";
                    case "jpeg", "jpg" -> "image/jpeg";
                    default -> throw new IllegalArgumentException("Solo se permiten imágenes PNG o JPEG.");
                };
                int ancho = lector.getWidth(0);
                int alto = lector.getHeight(0);
                if (ancho < 1 || alto < 1 || ancho > DIMENSION_MAXIMA || alto > DIMENSION_MAXIMA
                        || (long) ancho * alto > (long) DIMENSION_MAXIMA * DIMENSION_MAXIMA
                        || lector.read(0) == null) {
                    throw new IllegalArgumentException("La imagen no es válida o supera las dimensiones permitidas.");
                }
                return tipo;
            } finally {
                lector.dispose();
            }
        }
    }
}
