package com.utvt.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.utvt.model.Docente;

public interface DocenteRepository extends MongoRepository<Docente,String>{
}