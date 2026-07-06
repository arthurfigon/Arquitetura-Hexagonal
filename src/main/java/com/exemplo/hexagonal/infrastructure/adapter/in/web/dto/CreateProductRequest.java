package com.exemplo.hexagonal.infrastructure.adapter.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Dados necessários para cadastrar um novo produto")
public record CreateProductRequest(

        @Schema(description = "Nome do produto", example = "Teclado Mecânico")
        @NotBlank(message = "Nome é obrigatório")
        String name,

        @Schema(description = "Preço do produto, em reais", example = "249.90")
        @NotNull(message = "Preço é obrigatório")
        @DecimalMin(value = "0.0", inclusive = true, message = "Preço não pode ser negativo")
        BigDecimal price
) {
}
