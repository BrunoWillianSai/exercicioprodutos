package com.example.exerciciopedidos.dtos;

import java.time.LocalDate;

public record PedidoResponse(
    Long id,
    String numero,
    String quantidade,
    String endereco,
    String formapagamento,
    String descricao,
    LocalDate datapedido


) {}