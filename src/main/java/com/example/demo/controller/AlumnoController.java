package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.AlumnoService;

@Controller
public class AlumnoController {

    private final AlumnoService service;

    public AlumnoController(AlumnoService service) {
        this.service = service;
    }

    @GetMapping("/alumnos")
    public String list(Model model) {
        model.addAttribute("alumnos", service.findAll());
        model.addAttribute("promedio", String.format("%.2f", service.promedio()));
        return "alumnos";
    }

    @PostMapping("/alumnos/add")
    public String add(@RequestParam String nombre,
                      @RequestParam String apellido,
                      @RequestParam double calificacion) {
        service.add(nombre, apellido, calificacion);
        return "redirect:/alumnos";
    }

    @PostMapping("/alumnos/delete/{id}")
    public String delete(@PathVariable long id) {
        service.remove(id);
        return "redirect:/alumnos";
    }
}
