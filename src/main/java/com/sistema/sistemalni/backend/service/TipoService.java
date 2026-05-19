package com.sistema.sistemalni.backend.service;

import com.sistema.sistemalni.backend.model.entity.TipoEntity;
import com.sistema.sistemalni.backend.repository.TipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoService {

    private final TipoRepository repository;

    public TipoEntity salvar(TipoEntity tipoEntity) {
        return repository.save(tipoEntity);
    }

    public void excluir(String id) {
        repository.deleteById(id);
    }

    public List<TipoEntity> listarTodos() {
        return repository.findAll();
    }

//    public TipoEntity buscarPorTipo(int tipo) {
//        return repository.buscarPorTipo(tipo);
//    }

}
