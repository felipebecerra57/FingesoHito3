package com.example.demo.Repository;

import com.example.demo.Entity.usuario.usuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface usuarioRepository extends JpaRepository<usuarioEntity,Integer> {
}
