package com.utvt.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.utvt.model.Evaluacion;

@Repository
public interface EvaluacionRepository extends MongoRepository<Evaluacion, String> {

}