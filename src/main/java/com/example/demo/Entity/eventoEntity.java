package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "evento")
public class eventoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "tipoEvento", length = 80)
    private String tipoEvento;

    @Column(name = "fecha")
    private Date fecha;

    @Column(name = "ubicacion", length = 100)
    private String ubicacion;
}
