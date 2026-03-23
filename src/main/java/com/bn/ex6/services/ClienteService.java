package com.bn.ex6.services;

import com.bn.ex6.models.ClienteModel;
import com.bn.ex6.repositories.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public ClienteModel criarCliente(ClienteModel cliente) {
        return repository.save(cliente);
    }

    public List<ClienteModel> findAll() {
        return repository.findAll();
    }

    public ClienteModel buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deletarCliente(Long id) {
        repository.deleteById(id);
    }
}