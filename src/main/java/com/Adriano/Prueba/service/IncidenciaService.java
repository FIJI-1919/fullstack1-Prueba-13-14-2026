package com.Adriano.Prueba.service;

import com.Adriano.Prueba.model.Incidencia;
import com.Adriano.Prueba.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidenciaService {

    private final IncidenciaRepository repo;

    public IncidenciaService(IncidenciaRepository repo) {
        this.repo = repo;
    }

    public List<Incidencia> listar() {
        return repo.readAll();
    }

    public Incidencia crear(Incidencia i) {


        if (i.getDescripcion() == null || i.getDescripcion().isEmpty()) {
            throw new RuntimeException("La descripción es obligatoria");
        }

        return repo.guardar(i);
    }

    public Incidencia obtener(int id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Incidencia no encontrada"));
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}