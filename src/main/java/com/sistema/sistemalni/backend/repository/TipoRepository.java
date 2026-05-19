package com.sistema.sistemalni.backend.repository;

import com.sistema.sistemalni.backend.model.entity.TipoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.transaction.annotation.Transactional;

public interface TipoRepository extends MongoRepository<TipoEntity, String> {

//    TipoEntity buscarPorTipo(int tipo);

    @Transactional
    void deleteById(String id);

}
