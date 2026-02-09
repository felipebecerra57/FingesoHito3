package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "piuEntity")
public class piuEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "locacion", length = 80)
    private String locacion;

    @Column(name = "estado", length = 80)
    private String estado;


}
