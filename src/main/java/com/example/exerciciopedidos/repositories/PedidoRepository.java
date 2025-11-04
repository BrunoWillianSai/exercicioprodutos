package com.example.exerciciopedidos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.exerciciopedidos.entities.Pedido;;


@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
