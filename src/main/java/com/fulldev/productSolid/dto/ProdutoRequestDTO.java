package com.fulldev.productSolid.dto;

import jakarta.validation.constraints.*;

public record ProdutoRequestDTO(

        @NotBlank(message = "nome é obrigatorio")
        @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
        String nome,

        @NotNull
        @DecimalMin(value = "0.01", inclusive = true, message = "Preço deve ser maior que zero")
        @DecimalMax(value = "1000000.0", message = "Preço excede limite permitod")
        Double preco,

        @NotNull
        @Min(value = 0, message = "Quantidade não pode ser negativa")
        @Max(value = 10000, message = "Quantidade excede limite máximo")
        Integer quantidade
    ) {
}
