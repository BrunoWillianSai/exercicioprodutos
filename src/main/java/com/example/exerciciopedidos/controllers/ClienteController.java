package com.example.exerciciopedidos.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.exerciciopedidos.dtos.ClienteRequest;
import com.example.exerciciopedidos.dtos.ClienteResponse;
import com.example.exerciciopedidos.services.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cliente")
@CrossOrigin
public class ClienteController {
    
    @Autowired
    private ClienteService clienteService;


    // get normal
    // http://localhost:8080/cliente
    // resultado: ele mostra a lista de todas categorias
    @GetMapping
    public ResponseEntity<List<ClienteResponse>> getAllCliente() {
        List<ClienteResponse> cliente = clienteService.getAllCliente();
        return ResponseEntity.ok(cliente);
    }
    

    // cria e posta uma nova categoria
    // http://localhost:8080/categories
    /*
    {
        "name": "Smartphone"
    }
    */
    // resultado: ele salva e posta a categoria e mostra o que foi salvo
    @PostMapping
    public ResponseEntity<ClienteResponse> createCliente(@Valid @RequestBody ClienteRequest request) {
        ClienteResponse cliente = clienteService.createCliente(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(cliente.id())
            .toUri();
        return ResponseEntity.created(location).body(cliente);
    }


    // deletar
    // localhost:8080/categories/3
    // resultado: ele deleta a categoria com o id especificado (ou a que vc colocar dps da /)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return ResponseEntity.noContent().build();
    }
}


// GET (id) - Buscar todas as categorias
// GET - Buscar categoria por ID
// POST - Criar categoria
// PUT - Atualizar categoria
// DELETE - Deletar categoria