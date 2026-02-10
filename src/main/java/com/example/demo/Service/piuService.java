package com.example.demo.Service;


import com.example.demo.Entity.piuEntity;
import com.example.demo.Repository.piuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class piuService {
    private piuRepository  piuRepo;

    @Autowired
    public piuService(piuRepository piuRepo){
        this.piuRepo = piuRepo;
    }
    public List<piuEntity> findByLocacion(String locacion){
        return piuRepo.findByLocacion(locacion);
    }
    public List<piuEntity> findByEstado(String estado) {
        return piuRepo.findByEstado(estado);
    }
    public List<piuEntity> findAll(){
        return piuRepo.findAll();
    }
}
