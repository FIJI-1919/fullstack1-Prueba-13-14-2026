package com.Adriano.Prueba.controller;

import com.Adriano.Prueba.model.Incidencia;
import com.Adriano.Prueba.service.IncidenciaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/v1/incidencias")
public class IncidenciaController {

    private final IncidenciaService service;

    public IncidenciaController(IncidenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Incidencia> listar() {
        return service.listar();
    }

    @PostMapping
    public Incidencia crear(@RequestBody Incidencia i) {
        return service.crear(i);
    }

    @GetMapping("/{id}")
    public Incidencia obtener(@PathVariable int id) {
        return service.obtener(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        service.eliminar(id);
    }

    @GetMapping("/prioridad/{nivel}")
    public List<Incidencia> buscarPorPrioridad(@PathVariable String nivel) {
        return service.listar().stream()
                .filter(i -> i.getPrioridad().equalsIgnoreCase(nivel))
                .toList();
    }

}