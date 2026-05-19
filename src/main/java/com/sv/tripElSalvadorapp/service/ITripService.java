package com.sv.tripElSalvadorapp.service;

import java.util.List;
import com.sv.tripElSalvadorapp.model.Trip;

public interface ITripService {

    List<Trip> buscarTodos();

    Trip buscarPorId(int idTrip);

    void guardar(Trip trip);
    
    void eliminar(int idTrip);

}