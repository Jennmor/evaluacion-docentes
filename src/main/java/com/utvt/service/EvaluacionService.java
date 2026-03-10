package com.utvt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

import com.utvt.model.Evaluacion;
import com.utvt.repository.EvaluacionRepository;

@Service
public class EvaluacionService {

    @Autowired
    private EvaluacionRepository repository;

    // GUARDAR EVALUACION Y CALCULAR PROMEDIO
    public Evaluacion guardarEvaluacion(Evaluacion evaluacion){

        double suma = evaluacion.getRespuestas()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();

        double promedio = suma / evaluacion.getRespuestas().size();

        evaluacion.setPuntajeFinal(promedio);

        return repository.save(evaluacion);
    }

    // LISTAR TODAS
    public List<Evaluacion> obtenerTodas(){
        return repository.findAll();
    }

    // BUSCAR POR ID
    public Evaluacion obtenerPorId(String id){
        return repository.findById(id).orElse(null);
    }

    // ELIMINAR
    public void eliminar(String id){
        repository.deleteById(id);
    }

    // PROMEDIO POR DOCENTE
    public Map<String, Double> promedioPorDocente(){

        List<Evaluacion> lista = repository.findAll();

        Map<String, List<Double>> agrupado = new HashMap<>();

        for(Evaluacion e : lista){

            agrupado
            .computeIfAbsent(e.getDocenteId(), k -> new ArrayList<>())
            .add(e.getPuntajeFinal());
        }

        Map<String, Double> resultado = new HashMap<>();

        for(String docente : agrupado.keySet()){

            List<Double> puntajes = agrupado.get(docente);

            double promedio = puntajes
                    .stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0);

            resultado.put(docente, promedio);
        }

        return resultado;
    }
}