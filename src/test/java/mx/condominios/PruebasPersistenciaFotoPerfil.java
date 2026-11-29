package mx.condominios;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import mx.condominios.entities.Cuenta;
import mx.condominios.repositories.RepositorioCuentas;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class PruebasPersistenciaFotoPerfil {
    @Autowired
    private RepositorioCuentas cuentas;

    @Test
    void persisteYRecuperaLaFotoComoDatosBinarios() {
        byte[] foto = new byte[1024];
        for (int i = 0; i < foto.length; i++) {
            foto[i] = (byte) i;
        }

        Cuenta cuenta = new Cuenta();
        cuenta.correo = "foto@ejemplo.com";
        cuenta.contrasena = "hash";
        cuenta.fotoPerfil = foto;
        cuenta.fotoPerfilTipo = "image/png";
        Cuenta guardada = cuentas.saveAndFlush(cuenta);

        Cuenta recuperada = cuentas.findById(guardada.id).orElseThrow();
        assertArrayEquals(foto, recuperada.fotoPerfil);
        assertEquals("image/png", recuperada.fotoPerfilTipo);
        assertTrue(cuentas.existsByCorreoAndFotoPerfilIsNotNull(cuenta.correo));
    }
}
