package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "claseEntity")
public class claseEntity {

    @Column (name = "horario")
    private String horario;

    @Column(name = "profesor", length = 80)
    private String profesor;

    @Column(name = "ubicacion", length = 80)
    private String ubicacion;

    @Column(name = "alumnos")
    private List<String> alumnos;
}
