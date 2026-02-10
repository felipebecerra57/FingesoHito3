package com.example.demo.Repository;

import com.example.demo.Entity.usuario.usuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface usuarioRepository extends JpaRepository<usuarioEntity,Integer> {
    void eliminarUsuario(String rut);
    usuarioEntity guardarUsuario(usuarioEntity usuarioEntity);
    List<usuarioEntity> findAllUsuarios();
    usuarioEntity findByNombre(String nombre);
    usuarioEntity findByRut(String rut);
    usuarioEntity findByEmail(String email);
    List<usuarioEntity> findByRol(String Rol);

}
