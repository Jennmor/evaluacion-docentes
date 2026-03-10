package com.utvt.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.utvt.model.Cuestionario;

public interface CuestionarioRepository extends MongoRepository<Cuestionario,String>{

}