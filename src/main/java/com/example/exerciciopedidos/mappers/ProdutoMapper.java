package com.example.exerciciopedidos.mappers;

import com.example.exerciciopedidos.dtos.ProdutoRequest;
import com.example.exerciciopedidos.dtos.ProdutoResponse;
import com.example.exerciciopedidos.entities.Produto;

public class ProdutoMapper {
    
    // converte CarroRequest (dados vindos do cliente) para Carro (entidade do banco)
    // usada normalmente nos métodos POST e PUT
    public static Produto toEntity(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.setName(request.name());
        produto.setPreco(request.preco());
        return produto;
    }

    // converte Carro (entidade do banco) para CarroResponse (dados enviados ao cliente)
    // usada normalmente nos métodos GET e no retorno do POST e PUT
    public static ProdutoResponse toResponse(Produto produto) {
        return new ProdutoResponse(
            produto.getId(),
            produto.getName(),
            produto.getPreco()
        );
    }
}

