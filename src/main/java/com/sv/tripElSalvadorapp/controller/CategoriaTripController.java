package com.sv.tripElSalvadorapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sv.tripElSalvadorapp.model.Categoria;
import com.sv.tripElSalvadorapp.service.ICategoriaService;

@Controller
@RequestMapping(value = "/categorias")
public class CategoriaTripController {

    @Autowired
    private ICategoriaService serviceCategoria;

    @GetMapping("/index")
    public String mostrarIndex(Model model) {
        model.addAttribute("categorias", serviceCategoria.buscarTodas());
        return "categoriasTrip/listCategoria";
    }

    @GetMapping("/create")
    public String crear(Model model) {
        Categoria categoria = new Categoria();
        model.addAttribute("categoria", categoria);
        return "categoriasTrip/formCategoria";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Categoria categoria) {
        serviceCategoria.guardar(categoria);
        return "redirect:/categorias/index";
    }
}