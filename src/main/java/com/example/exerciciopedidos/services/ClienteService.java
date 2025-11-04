package com.example.exerciciopedidos.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exerciciopedidos.dtos.ClienteRequest;
import com.example.exerciciopedidos.dtos.ClienteResponse;
import com.example.exerciciopedidos.repositories.ClienteRepository;

import com.example.exerciciopedidos.entities.Cliente;
import com.example.exerciciopedidos.mappers.ClienteMapper;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClienteService {
    

    @Autowired
    private ClienteRepository clienteRepository;

    
    public List<ClienteResponse> getAllCliente() {
        return clienteRepository.findAll()
            .stream()
            .map(ClienteMapper::toResponse)
            .toList();
    }
    
    public ClienteResponse createCliente(ClienteRequest request) {
        Cliente cliente = ClienteMapper.toEntity(request);
        cliente = clienteRepository.save(cliente);
        return ClienteMapper.toResponse(cliente);
    }
    
    
    public void deleteCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new EntityNotFoundException("Cliente não encontrada");
        }
        clienteRepository.deleteById(id);
    }

}