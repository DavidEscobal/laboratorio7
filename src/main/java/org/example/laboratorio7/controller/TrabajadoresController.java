package org.example.laboratorio7.controller;


import org.example.laboratorio7.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
@RequestMapping("/Trabajadores")
public class TrabajadoresController {

    final TrabajadorRepository trabajadorRepository;

    public TrabajadoresController(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }

    @GetMapping(value = {"", "/", "/lista"})
    public String listarTrabajadores(Model model) {
        model.addAttribute("listaTrabajadores", trabajadorRepository.findAll());
        return "lista";
    }


}