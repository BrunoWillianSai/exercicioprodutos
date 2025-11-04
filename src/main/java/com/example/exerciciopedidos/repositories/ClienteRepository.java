package com.example.exerciciopedidos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.exerciciopedidos.entities.Cliente;;


@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
