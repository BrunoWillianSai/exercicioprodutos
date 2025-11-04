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

import com.example.exerciciopedidos.dtos.ProdutoRequest;
import com.example.exerciciopedidos.dtos.ProdutoResponse;
import com.example.exerciciopedidos.services.ProdutoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produto")
@CrossOrigin
public class ProdutoController {
    
    @Autowired
    private ProdutoService ProdutoService;


    // get normal
    // http://localhost:8080/categories
    // resultado: ele mostra a lista de todas categorias
    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> getAllProduto() {
        List<ProdutoResponse> produto = ProdutoService.getAllProduto();
        return ResponseEntity.ok(produto);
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
    public ResponseEntity<ProdutoResponse> createProduto(@Valid @RequestBody ProdutoRequest request) {
        ProdutoResponse produto = ProdutoService.createProduto(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(produto.id())
            .toUri();
        return ResponseEntity.created(location).body(produto);
    }


    // deletar
    // localhost:8080/categories/3
    // resultado: ele deleta a categoria com o id especificado (ou a que vc colocar dps da /)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduto(@PathVariable Long id) {
        ProdutoService.deleteProduto(id);
        return ResponseEntity.noContent().build();
    }
}


// GET (id) - Buscar todas as categorias
// GET - Buscar categoria por ID
// POST - Criar categoria
// PUT - Atualizar categoria
// DELETE - Deletar categoria