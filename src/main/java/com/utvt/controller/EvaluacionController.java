package com.utvt.controller;

import com.utvt.model.Cuestionario;
import com.utvt.repository.CuestionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class EvaluacionController {

    @Autowired
    private CuestionarioRepository cuestionarioRepository;


    // REDIRECCION PRINCIPAL
    @GetMapping("/evaluaciones")
    public String inicioEvaluaciones() {
        return "redirect:/evaluaciones/reporte";
    }


    // REPORTE DE ESTADISTICAS
    @GetMapping("/evaluaciones/reporte")
    public String reporte(Model model) {

        List<Cuestionario> cuestionarios = cuestionarioRepository.findAll();

        Map<String, List<Double>> datos = new HashMap<>();

        for (Cuestionario c : cuestionarios) {

            double promedio = c.getRespuestas()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0);

            datos
            .computeIfAbsent(c.getDocenteNombre(), k -> new ArrayList<>())
            .add(promedio);
        }

        Map<String, Double> promedios = new HashMap<>();

        for (String docente : datos.keySet()) {

            double promedioDocente = datos.get(docente)
                    .stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0);

            promedios.put(docente, promedioDocente);
        }

        model.addAttribute("promedios", promedios);

        return "evaluaciones/reporte";
    }

}