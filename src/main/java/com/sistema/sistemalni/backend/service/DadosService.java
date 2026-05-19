package com.sistema.sistemalni.backend.service;

import com.sistema.sistemalni.backend.model.entity.DadosEntity;
import com.sistema.sistemalni.backend.repository.DadosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DadosService {

    private final DadosRepository repository;

    public DadosEntity salvar(DadosEntity dadosEntity) {
        return repository.save(dadosEntity);
    }

    public void excluir(String id) {
        repository.deleteById(id);
    }

    public List<DadosEntity> listarTodos() {

        return repository.findAll();
    }

}
