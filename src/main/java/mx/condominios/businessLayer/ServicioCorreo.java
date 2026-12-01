package mx.condominios.businessLayer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ServicioCorreo {
    private final JavaMailSender remitenteCorreo;
    private final String correoRemitente;

    public ServicioCorreo(JavaMailSender remitenteCorreo, @Value("${app.correo.remitente}") String correoRemitente) {
        this.remitenteCorreo = remitenteCorreo;
        this.correoRemitente = correoRemitente;
    }

    public void enviarCuentaCreada(String correoDestino) {
        var mensaje = new SimpleMailMessage();
        mensaje.setFrom(correoRemitente);
        mensaje.setTo(correoDestino);
        mensaje.setSubject("cuenta creada");
        mensaje.setText("cuenta creada");
        remitenteCorreo.send(mensaje);
    }
}
