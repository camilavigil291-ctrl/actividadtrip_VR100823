package com.sv.tripElSalvadorapp.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sv.tripElSalvadorapp.model.Categoria;
import com.sv.tripElSalvadorapp.model.Trip;

@Service
public class TripServiceImpl implements ITripService {

    private List<Trip> lista = null;

    public TripServiceImpl() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        lista = new LinkedList<>();

        try {
            Categoria cat1 = new Categoria();
            cat1.setId(1);
            cat1.setNombre("En las playas");
            cat1.setDescripcion("Trips de playa");

            Categoria cat2 = new Categoria();
            cat2.setId(2);
            cat2.setNombre("Montaña");
            cat2.setDescripcion("Trips de montaña");

            Categoria cat3 = new Categoria();
            cat3.setId(3);
            cat3.setNombre("Aventura");
            cat3.setDescripcion("Trips de aventura");

            Categoria cat4 = new Categoria();
            cat4.setId(4);
            cat4.setNombre("Turismo");
            cat4.setDescripcion("Trips turísticos");

            Trip trip1 = new Trip();
            trip1.setId(1);
            trip1.setNombre("Rapel en Volcatenango");
            trip1.setDescripcion("Hacer rapel en los circuitos de Volcatenango");
            trip1.setFecha(sdf.parse("10-05-2022"));
            trip1.setCosto(5.0);
            trip1.setDestacado(1);
            trip1.setImagen("trip1.png");
            trip1.setCategoria(cat3);
            trip1.setEstatus("Publicada");
            trip1.setDetalles("Actividad extrema de rapel en los circuitos de Volcatenango.");

            Trip trip2 = new Trip();
            trip2.setId(2);
            trip2.setNombre("Deslizador en El Picnic");
            trip2.setDescripcion("Deslizarte en un divertido tobogán sobre la colina");
            trip2.setFecha(sdf.parse("10-05-2022"));
            trip2.setCosto(5.0);
            trip2.setDestacado(1);
            trip2.setImagen("trip2.png");
            trip2.setCategoria(cat4);
            trip2.setEstatus("Publicada");
            trip2.setDetalles("Experiencia recreativa con deslizador en el parque El Picnic.");

            Trip trip3 = new Trip();
            trip3.setId(3);
            trip3.setNombre("Comida y Flores");
            trip3.setDescripcion("Disfrute de un amplio jardín con flores");
            trip3.setFecha(sdf.parse("10-05-2022"));
            trip3.setCosto(1.0);
            trip3.setDestacado(0);
            trip3.setImagen("trip3.png");
            trip3.setCategoria(cat1);
            trip3.setEstatus("Creada");
            trip3.setDetalles("Paseo relajante para disfrutar jardines, flores y comida.");

            Trip trip4 = new Trip();
            trip4.setId(4);
            trip4.setNombre("Caminatas");
            trip4.setDescripcion("Disfruta de hacer senderismo");
            trip4.setFecha(sdf.parse("01-02-2022"));
            trip4.setCosto(1.0);
            trip4.setDestacado(0);
            trip4.setImagen("no-image.png");
            trip4.setCategoria(cat2);
            trip4.setEstatus("Creada");
            trip4.setDetalles("Recorrido ideal para senderismo y contacto con la naturaleza.");

            lista.add(trip1);
            lista.add(trip2);
            lista.add(trip3);
            lista.add(trip4);

        } catch (ParseException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Trip> buscarTodos() {
        return lista;
    }

    @Override
    public Trip buscarPorId(int idTrip) {
        for (Trip t : lista) {
            if (t.getId() == idTrip) {
                return t;
            }
        }
        return null;
    }

    @Override
    public void guardar(Trip trip) {
        int nuevoId = 1;

        if (!lista.isEmpty()) {
            nuevoId = lista.get(lista.size() - 1).getId() + 1;
        }

        trip.setId(nuevoId);
        lista.add(trip);

        System.out.println("Trip guardado: " + trip);
    }

    @Override
    public void eliminar(int idTrip) {
        lista.removeIf(trip -> trip.getId() == idTrip);
    }
}