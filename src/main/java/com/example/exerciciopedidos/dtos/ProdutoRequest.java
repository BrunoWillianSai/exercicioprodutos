package com.example.exerciciopedidos.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;




public record ProdutoRequest(


    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 2, max = 80, message = "O nome deve ter entre 3 e 80 caracteres")
    String name,

    @NotNull(message = "O preço é obrigatório")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
    Double preco

){}
