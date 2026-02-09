package com.example.demo.Entity.usuario;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
@DiscriminatorValue("alumno")
public class alumnoEntity extends usuarioEntity {
}
