package mx.condominios.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "condo")
public class Condominio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(name = "nombre")
    public String nombre;
    @Column(name = "ubicacion")
    public String ubicacion;
    @Column(name = "recamaras")
    public int recamaras;
    @Column(name = "area")
    public int area;
    @Column(name = "precio")
    public int precio;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getRecamaras() {
        return recamaras;
    }

    public int getArea() {
        return area;
    }

    public int getPrecio() {
        return precio;
    }
}
