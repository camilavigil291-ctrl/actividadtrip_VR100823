package com.sv.tripElSalvadorapp.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sv.tripElSalvadorapp.model.Trip;

@Controller
public class HomeController {

    @GetMapping("/listado")
    public String mostrarListado(Model model) {
        model.addAttribute("listadoTrips", getTrips());
        return "trips/listado";
    }

    @GetMapping("/tabla")
    public String mostrarTabla(Model model) {
        model.addAttribute("trips", getTrips());
        return "trips/tabla";
    }

    private List<Trip> getTrips() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        List<Trip> lista = new LinkedList<>();

        try {
            Trip trip1 = new Trip();
            trip1.setId(1);
            trip1.setNombre("Rapel en Volcatenango");
            trip1.setDescripcion("Hacer rapel en los circuitos de Volcatenango");
            trip1.setFecha(sdf.parse("10-05-2022"));
            trip1.setCosto(5.0);
            trip1.setDestacado(1);
            trip1.setImagen("trip1.png");

            Trip trip2 = new Trip();
            trip2.setId(2);
            trip2.setNombre("Deslizador en El Picnic");
            trip2.setDescripcion("Deslizarte en un divertido tobogan sobre la colina");
            trip2.setFecha(sdf.parse("10-05-2022"));
            trip2.setCosto(5.0);
            trip2.setDestacado(1);
            trip2.setImagen("trip2.png");

            Trip trip3 = new Trip();
            trip3.setId(3);
            trip3.setNombre("Comida y Flores");
            trip3.setDescripcion("Disfrutar de un amplio jardín el cual podrás comprar flores");
            trip3.setFecha(sdf.parse("10-05-2022"));
            trip3.setCosto(1.0);
            trip3.setDestacado(0);
            trip3.setImagen("trip3.png");

            Trip trip4 = new Trip();
            trip4.setId(4);
            trip4.setNombre("Caminatas");
            trip4.setDescripcion("Disfruta hacer senderismo por las montañas chalatecas");
            trip4.setFecha(sdf.parse("01-02-2022"));
            trip4.setCosto(10.0);
            trip4.setDestacado(1);
            trip4.setImagen("trip4.png");

            lista.add(trip1);
            lista.add(trip2);
            lista.add(trip3);
            lista.add(trip4);

        } catch (ParseException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }
}