package com.Adriano.Prueba.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.Adriano.Prueba.model.Incidencia;

@Repository
public class IncidenciaRepository {

    private List<Incidencia> lista = new ArrayList<>();

    public List<Incidencia> readAll() {
        return lista;
    }

    public Incidencia create(Incidencia i) {
        lista.add(i);
        return i;
    }

    public Incidencia findById(int id) {
        for (Incidencia i : lista) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    public void delete(int id) {
        lista.removeIf(i -> i.getId() == id);
    }
}