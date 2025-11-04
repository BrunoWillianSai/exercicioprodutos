package com.example.exerciciopedidos.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.exerciciopedidos.dtos.ProdutoRequest;
import com.example.exerciciopedidos.dtos.ProdutoResponse;
import com.example.exerciciopedidos.repositories.ProdutoRepository;
import com.example.exerciciopedidos.entities.Produto;
import com.example.exerciciopedidos.mappers.ProdutoMapper;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoService {
    

    @Autowired
    private ProdutoRepository produtoRepository;

    
    public List<ProdutoResponse> getAllProduto() {
        return produtoRepository.findAll()
            .stream()
            .map(ProdutoMapper::toResponse)
            .toList();
    }
    
    public ProdutoResponse createProduto(ProdutoRequest request) {
        Produto produto = ProdutoMapper.toEntity(request);
        produto = produtoRepository.save(produto);
        return ProdutoMapper.toResponse(produto);
    }
    
    
    public void deleteProduto(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new EntityNotFoundException("Produto não encontrada");
        }
        produtoRepository.deleteById(id);
    }

}