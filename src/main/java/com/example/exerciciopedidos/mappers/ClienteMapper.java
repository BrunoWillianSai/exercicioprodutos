package com.example.exerciciopedidos.mappers;

import com.example.exerciciopedidos.dtos.ClienteRequest;
import com.example.exerciciopedidos.dtos.ClienteResponse;
import com.example.exerciciopedidos.entities.Cliente;

public class ClienteMapper {
    
    // converte CarroRequest (dados vindos do cliente) para Carro (entidade do banco)
    // usada normalmente nos métodos POST e PUT
    public static Cliente toEntity(ClienteRequest request) {
        Cliente cliente = new Cliente();
        cliente.setName(request.name());
        cliente.setTelefone(request.telefone());
        return cliente;
    }

    // converte Carro (entidade do banco) para CarroResponse (dados enviados ao cliente)
    // usada normalmente nos métodos GET e no retorno do POST e PUT
    public static ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(
            cliente.getId(),
            cliente.getName(),
            cliente.getTelefone()
        );
    }
}
