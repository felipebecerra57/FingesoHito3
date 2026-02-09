package com.example.demo.Entity.usuario;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Data
@Table(name = "usuarioEntity")
public class usuarioEntity {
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
