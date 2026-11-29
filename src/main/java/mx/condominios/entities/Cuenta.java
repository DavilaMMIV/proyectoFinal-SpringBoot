package mx.condominios.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "account")
public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(name = "correo", nullable = false, unique = true)
    public String correo;
    @Column(name = "contrasena", nullable = false)
    public String contrasena;
    @Column(name = "nombre")
    public String nombre;
    @Column(name = "telefono")
    public String telefono;
    @Column(name = "rol")
    public String rol;
    @Column(name = "foto_perfil", length = 2097152)
    public byte[] fotoPerfil;
    @Column(name = "foto_perfil_tipo", length = 20)
    public String fotoPerfilTipo;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }
}
