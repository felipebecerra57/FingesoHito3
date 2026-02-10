package com.example.demo.Repository;

import com.example.demo.Entity.piuEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface piuRepository extends JpaRepository<piuEntity, Integer> {
    List<piuEntity> findByEstado(String estado);
    List<piuEntity> findByLocacion(String locacion);
    List<piuEntity> findAll();
}
