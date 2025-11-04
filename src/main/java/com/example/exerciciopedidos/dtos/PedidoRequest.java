package com.example.exerciciopedidos.dtos;

import java.time.LocalDate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;




public record PedidoRequest(



    @NotBlank(message = "O número do pedido é obrigatório")
    @Size(min = 1, max = 5, message = "O número do pedido deve ter até 5 caracteres")
    String numero,

    @NotBlank(message = "A quantidade de produtos é obrigatório")
    @Size(min = 1, max = 5, message = "A quantidade de produtos deve ter até 5 caracteres")
    String quantidade,

    @NotBlank(message = "O endereço é obrigatório")
    @Size(min = 5, max = 100, message = "O endereço deve ter entre 5 e 100 caracteres")
    String endereco,

    @NotBlank(message = "A forma de pagamento é obrigatório")
    @Size(min = 3, max = 35, message = "A forma de pagamento deve ter entre 3 e 35 caracteres")
    String formapagamento,

    @NotBlank(message = "A descrição é obrigatória")
    @Size(min = 2, max = 300, message = "A descrição deve ter entre 2 e 300 caracteres")
    String descricao,

    @NotNull(message = "A data é obrigatória")
    @PastOrPresent(message = "A data não pode ser futura")
    LocalDate datapedido

){}
