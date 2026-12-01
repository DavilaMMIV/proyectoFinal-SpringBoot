package mx.condominios.businessLayer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

class PruebasServicioCorreo {
    @Test
    void enviaCuentaCreadaComoTextoPlano() {
        var remitenteCorreo = mock(JavaMailSender.class);
        var servicio = new ServicioCorreo(remitenteCorreo, "no-reply@example.com");

        servicio.enviarCuentaCreada("usuario@example.com");

        var captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(remitenteCorreo).send(captor.capture());
        var mensaje = captor.getValue();
        assertEquals("no-reply@example.com", mensaje.getFrom());
        assertEquals("usuario@example.com", mensaje.getTo()[0]);
        assertEquals("cuenta creada", mensaje.getSubject());
        assertEquals("cuenta creada", mensaje.getText());
    }
}
