package com.utvt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.utvt.model.Docente;
import com.utvt.repository.DocenteRepository;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository repository;

    public List<Docente> listar(){
        return repository.findAll();
    }

    public Docente guardar(Docente docente){
        return repository.save(docente);
    }

    public Docente obtenerPorId(String id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(String id){
        repository.deleteById(id);
    }
}