package com.example.demo.Service;

import com.example.demo.Entity.eventoEntity;
import com.example.demo.Repository.eventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class eventoService {
    private eventoRepository eventoRepo;

    @Autowired
    public eventoService(eventoRepository eventoRepo) {
        this.eventoRepo = eventoRepo;
    }
    public List<eventoEntity> findByFecha(LocalDate fecha) {
        return eventoRepo.findByFecha(fecha);
    }
    public List<eventoEntity> findByUbicacion(String ubicacion) {
        return eventoRepo.findByUbicacion(ubicacion);
    }
    public List<eventoEntity> findByTipoEvento(String tipoEvento) {
        return eventoRepo.findByTipoEvento(tipoEvento);
    }
}
