package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Usuario")
public class Usuario {
    @Id
    @Column(name = "nombre", length = 80)
    private String nombre;

    @Column(name = "rut", length = 9)
    private String rut;

    @Column(name = "rol", length = 40)
    private String rol;

    @Column(name = "correo", length = 80)
    private String correo;

    @Column(name = "contraseña", length = 80)
    private String contraseña;
}
