package com.example.collection.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.example.collection.model.Opinion;
import com.example.collection.repository.OpinionRepository;

@Service
public class OpinionService {

    @Autowired
    private OpinionRepository repo;

    @Autowired
    private MongoTemplate mongoTemplate;

    // Obtener todas las opiniones
    public List<Opinion> getAll() {
        return repo.findAll();
    }

    // Buscar opiniones por el nombre del modelo de celular (Filtro Regex)
    public List<Opinion> searchByModelo(String modelo) {
        Query query = new Query();
        query.addCriteria(Criteria.where("modelo").regex("^" + modelo, "i")); // "i" es para ignorar mayúsculas/minúsculas
        return mongoTemplate.find(query, Opinion.class);
    }
}