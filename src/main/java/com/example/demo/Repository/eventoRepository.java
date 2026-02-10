package com.example.demo.Repository;

import com.example.demo.Entity.eventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface eventoRepository extends JpaRepository<eventoEntity,Integer> {
    List<eventoEntity> findByFecha(LocalDate fecha);
    List<eventoEntity> findByUbicacion(String ubicacion);
    List<eventoEntity> findByTipoEvento(String tipoEvento);
}
