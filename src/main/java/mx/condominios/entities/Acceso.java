package mx.condominios.entities;

import jakarta.persistence.*;
import java.time.*;

@Entity
public class Acceso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "alquiler_id")
    public Alquiler alquiler;
    @Column(name = "persona", nullable = false, length = 120)
    public String persona;
    @Column(name = "tipo", nullable = false)
    public String tipo;
    @Column(name = "codigo", unique = true)
    public String codigo;
    @Column(name = "fecha_visita")
    public LocalDate fechaVisita;
    @Column(name = "cancelado")
    public boolean cancelado;
    @Column(name = "entrada")
    public LocalDateTime entrada;
    @Column(name = "salida")
    public LocalDateTime salida;
    @Column(name = "registrado_por")
    public String registradoPor;
    @Column(name = "salida_por")
    public String salidaPor;

    public Long getId() {
        return id;
    }

    public Alquiler getAlquiler() {
        return alquiler;
    }

    public String getPersona() {
        return persona;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaVisita() {
        return fechaVisita;
    }

    public boolean isCancelado() {
        return cancelado;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public String getRegistradoPor() {
        return registradoPor;
    }

    public String getSalidaPor() {
        return salidaPor;
    }

    public String getEstado() {
        if (cancelado)
            return "Cancelado";
        if (salida != null)
            return "Salida registrada";
        if (entrada != null)
            return "Dentro";
        if (fechaVisita != null && fechaVisita.isBefore(LocalDate.now()))
            return "Vencido";
        return "Autorizado";
    }
}
