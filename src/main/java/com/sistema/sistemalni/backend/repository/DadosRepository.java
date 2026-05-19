package com.sistema.sistemalni.backend.repository;

import com.sistema.sistemalni.backend.model.entity.DadosEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DadosRepository extends MongoRepository<DadosEntity, String> {


}
