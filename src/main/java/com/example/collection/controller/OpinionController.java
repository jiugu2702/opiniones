package com.example.collection.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.collection.model.Opinion;
import com.example.collection.service.OpinionService;

@RestController
@RequestMapping("/api/opiniones")
@CrossOrigin(origins = "*")
public class OpinionController {

    @Autowired
    private OpinionService service;

    // Endpoint para obtener todas las opiniones
    // URL: http://localhost:8080/api/opiniones
    @GetMapping
    public List<Opinion> getAll() {
        return service.getAll();
    }

    // Endpoint para buscar opiniones por modelo
    // URL de ejemplo: http://localhost:8080/api/opiniones/buscar/OnePlus
    @GetMapping("/buscar/{modelo}")
    public List<Opinion> searchByModelo(@PathVariable String modelo) {
        return service.searchByModelo(modelo);
    }
}