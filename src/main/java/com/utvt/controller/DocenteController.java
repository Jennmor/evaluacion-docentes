package com.utvt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.utvt.model.Docente;
import com.utvt.service.DocenteService;

@Controller
@RequestMapping("/docentes")
public class DocenteController {

    @Autowired
    private DocenteService service;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("lista", service.listar());
        return "docentes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("docente", new Docente());
        return "docentes/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Docente docente){

        service.guardar(docente);

        return "redirect:/docentes";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable String id, Model model){

        model.addAttribute("docente", service.obtenerPorId(id));

        return "docentes/ver";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model){

        model.addAttribute("docente", service.obtenerPorId(id));

        return "docentes/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id){

        service.eliminar(id);

        return "redirect:/docentes?eliminado";
    }
}