package com.utvt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utvt.model.Estudiante;
import com.utvt.repository.EstudianteRepository;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repository;

    public List<Estudiante> listar(){
        return repository.findAll();
    }

    public Estudiante guardar(Estudiante estudiante){
        return repository.save(estudiante);
    }

    public Estudiante obtenerPorId(String id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(String id){
        repository.deleteById(id);
    }

}