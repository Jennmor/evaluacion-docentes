package com.utvt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.utvt.model.Cuestionario;
import com.utvt.repository.CuestionarioRepository;

@Service
public class CuestionarioService {

    @Autowired
    private CuestionarioRepository repository;

    public List<Cuestionario> listar(){
        return repository.findAll();
    }

    public Cuestionario guardar(Cuestionario cuestionario){

        if(cuestionario.getRespuestas()!=null && !cuestionario.getRespuestas().isEmpty()){

            double suma = cuestionario.getRespuestas()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            double promedio = suma / cuestionario.getRespuestas().size();

            cuestionario.setPromedio(promedio);
        }

        return repository.save(cuestionario);
    }

    public Cuestionario obtenerPorId(String id){
        return repository.findById(id).orElse(null);
    }

    public void eliminar(String id){
        repository.deleteById(id);
    }
}