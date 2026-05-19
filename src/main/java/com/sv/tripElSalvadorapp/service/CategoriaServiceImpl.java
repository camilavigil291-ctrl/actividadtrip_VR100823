package com.sv.tripElSalvadorapp.service;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sv.tripElSalvadorapp.model.Categoria;

@Service
public class CategoriaServiceImpl implements ICategoriaService {

    private List<Categoria> lista = null;

    public CategoriaServiceImpl() {
        lista = new LinkedList<Categoria>();

        Categoria c1 = new Categoria();
        c1.setId(1);
        c1.setNombre("En las playas");
        c1.setDescripcion("Trips de playa");

        Categoria c2 = new Categoria();
        c2.setId(2);
        c2.setNombre("Montaña");
        c2.setDescripcion("Trips de montaña");

        Categoria c3 = new Categoria();
        c3.setId(3);
        c3.setNombre("Aventura");
        c3.setDescripcion("Trips de aventura");

        Categoria c4 = new Categoria();
        c4.setId(4);
        c4.setNombre("Turismo");
        c4.setDescripcion("Trips turísticos");

        lista.add(c1);
        lista.add(c2);
        lista.add(c3);
        lista.add(c4);
    }

    @Override
    public void guardar(Categoria categoria) {
        int nuevoId = 1;

        if (!lista.isEmpty()) {
            nuevoId = lista.get(lista.size() - 1).getId() + 1;
        }

        categoria.setId(nuevoId);
        lista.add(categoria);
    }

    @Override
    public List<Categoria> buscarTodas() {
        return lista;
    }

    @Override
    public void eliminar(Integer idCategoria) {
        Categoria categoria = null;

        for (Categoria c : lista) {
            if (c.getId().equals(idCategoria)) {
                categoria = c;
                break;
            }
        }

        if (categoria != null) {
            lista.remove(categoria);
        }
    }
}