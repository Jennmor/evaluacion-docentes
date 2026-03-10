package com.utvt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.utvt.model.Cuestionario;
import com.utvt.repository.DocenteRepository;
import com.utvt.service.CuestionarioService;

@Controller
@RequestMapping("/cuestionarios")
public class CuestionarioController {

    @Autowired
    private CuestionarioService service;

    @Autowired
    private DocenteRepository docenteRepository;

    @GetMapping
    public String listar(Model model){

        model.addAttribute("lista", service.listar());

        return "cuestionarios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){

        model.addAttribute("cuestionario", new Cuestionario());
        model.addAttribute("docentes", docenteRepository.findAll());

        return "cuestionarios/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cuestionario cuestionario){

        service.guardar(cuestionario);

        return "redirect:/cuestionarios";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable String id, Model model){

        model.addAttribute("cuestionario", service.obtenerPorId(id));

        return "cuestionarios/ver";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id){

        service.eliminar(id);

        return "redirect:/cuestionarios";
    }

}