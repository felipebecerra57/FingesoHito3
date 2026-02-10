package com.example.demo.Service;

import com.example.demo.Entity.usuario.usuarioEntity;
import com.example.demo.Repository.usuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class usuarioService {
    private usuarioRepository usuarioRepo;

    @Autowired
    public usuarioService(usuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }
    public usuarioEntity guardarUsuario(usuarioEntity usuarioEntity) {
        return usuarioRepo.save(usuarioEntity);
    }
    public List<usuarioEntity> findAllUsuarios() {
        return usuarioRepo.findAll();
    }
    public void eliminarUsuario(String rut){
        usuarioRepo.deleteById(Integer.valueOf(rut));
    }

    public usuarioEntity actualizarUsuario(usuarioEntity usuarioEntity){
        return usuarioRepo.save(usuarioEntity);
    }
    public usuarioEntity findByNombre(String nombre){
        return usuarioRepo.findByNombre(nombre);
    }
    public usuarioEntity findByRut(String rut){
        return usuarioRepo.findByRut(rut);
    }
    public usuarioEntity findByEmail(String email){
        return usuarioRepo.findByEmail(email);
    }
    public List<usuarioEntity> findByRol(String Rol){
        return usuarioRepo.findByRol(Rol);
    }
}
