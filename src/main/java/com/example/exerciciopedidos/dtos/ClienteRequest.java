package com.example.exerciciopedidos.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;




public record ClienteRequest(


    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
    String name,

    @NotBlank(message = "O telefone é obrigatório")
    @Size(min = 11, max = 11, message = "O telefone deve ter 11 caracteres")
    String telefone

){}
