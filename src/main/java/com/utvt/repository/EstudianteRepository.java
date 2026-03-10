package com.utvt.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.utvt.model.Estudiante;

public interface EstudianteRepository extends MongoRepository<Estudiante, String> {

}