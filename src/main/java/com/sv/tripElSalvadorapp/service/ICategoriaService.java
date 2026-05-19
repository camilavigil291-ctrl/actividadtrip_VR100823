package com.sv.tripElSalvadorapp.service;

import java.util.List;
import com.sv.tripElSalvadorapp.model.Categoria;

public interface ICategoriaService {

    void guardar(Categoria categoria);

    List<Categoria> buscarTodas();

    void eliminar(Integer idCategoria);
}