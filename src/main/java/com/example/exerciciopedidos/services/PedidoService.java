package com.example.exerciciopedidos.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.exerciciopedidos.dtos.PedidoRequest;
import com.example.exerciciopedidos.dtos.PedidoResponse;
import com.example.exerciciopedidos.repositories.PedidoRepository;
import com.example.exerciciopedidos.entities.Pedido;
import com.example.exerciciopedidos.mappers.PedidoMapper;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PedidoService {
    

    @Autowired
    private PedidoRepository pedidoRepository;

    
    public List<PedidoResponse> getAllPedido() {
        return pedidoRepository.findAll()
            .stream()
            .map(PedidoMapper::toResponse)
            .toList();
    }
    
    public PedidoResponse createPedido(PedidoRequest request) {
        Pedido pedido = PedidoMapper.toEntity(request);
        pedido = pedidoRepository.save(pedido);
        return PedidoMapper.toResponse(pedido);
    }
    
    
    public void deletePedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new EntityNotFoundException("pedido não encontrada");
        }
        pedidoRepository.deleteById(id);
    }

}