package com.utvt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.utvt.model.Estudiante;
import com.utvt.service.EstudianteService;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("lista", service.listar());
        return "estudiantes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("estudiante", new Estudiante());
        return "estudiantes/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Estudiante estudiante){

        service.guardar(estudiante);

        return "redirect:/estudiantes";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable String id, Model model){

        model.addAttribute("estudiante", service.obtenerPorId(id));

        return "estudiantes/ver";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model){

        model.addAttribute("estudiante", service.obtenerPorId(id));

        return "estudiantes/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id){

        service.eliminar(id);

        return "redirect:/estudiantes?eliminado";
    }

}