package com.example.exerciciopedidos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.example.exerciciopedidos.entities.Produto;;


@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
