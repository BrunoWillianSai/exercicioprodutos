package com.example.exerciciopedidos.entities;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_PEDIDO")
public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private String quantidade;
    private String endereco;
    private String formapagamento;
    private String descricao;
    private LocalDate datapedido;

    
     @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    
    public Pedido() {}
    
    public Pedido(Long id, String numero, String quantidade, String endereco, String formapagamento, String descricao, LocalDate datapedido )
    {
        this.id = id;
        this.numero = numero;
        this.quantidade = quantidade;
        this.endereco = endereco;
        this.formapagamento = formapagamento;
        this.descricao = descricao;
        this.datapedido = datapedido;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getFormapagamento() {
        return formapagamento;
    }
    
    public void setFormapagamento(String formapagamento) {
        this.formapagamento = formapagamento;
    }

    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDatapedido() {
        return datapedido;
    }
    
    public void setDatapedido(LocalDate datapedido) {
        this.datapedido = datapedido;
    }
    
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Pedido other = (Pedido) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}