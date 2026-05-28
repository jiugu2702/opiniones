package com.example.collection.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.collection.model.Opinion;

@Repository
public interface OpinionRepository extends MongoRepository<Opinion, String> {
}