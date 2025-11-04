package com.example.exerciciopedidos.mappers;

import com.example.exerciciopedidos.dtos.PedidoRequest;
import com.example.exerciciopedidos.dtos.PedidoResponse;
import com.example.exerciciopedidos.entities.Pedido;

public class PedidoMapper {
    
    // converte CarroRequest (dados vindos do cliente) para Carro (entidade do banco)
    // usada normalmente nos métodos POST e PUT
    public static Pedido toEntity(PedidoRequest request) {
        Pedido pedido = new Pedido();
        pedido.setNumero(request.numero());
        pedido.setQuantidade(request.quantidade());
        pedido.setEndereco(request.endereco());
        pedido.setFormapagamento(request.formapagamento());
        pedido.setDescricao(request.descricao());
        pedido.setDatapedido(request.datapedido());
        return pedido;
    }

    // converte Carro (entidade do banco) para CarroResponse (dados enviados ao cliente)
    // usada normalmente nos métodos GET e no retorno do POST e PUT
    public static PedidoResponse toResponse(Pedido pedido) {
        return new PedidoResponse(
            pedido.getId(),
            pedido.getNumero(),
            pedido.getQuantidade(),
            pedido.getEndereco(),
            pedido.getFormapagamento(),
            pedido.getDescricao(),
            pedido.getDatapedido()
        );
    }
}

