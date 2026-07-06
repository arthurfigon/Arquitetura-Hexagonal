package com.exemplo.hexagonal.infrastructure.adapter.in.web.dto;

import com.exemplo.hexagonal.domain.model.Product;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.UUID;

@Schema(description = "Representação de um produto")
public record ProductResponse(

        @Schema(description = "Identificador único do produto", example = "6a36d3d0-4661-4ef9-8ea5-607a0df96662")
        UUID id,

        @Schema(description = "Nome do produto", example = "Teclado Mecânico")
        String name,

        @Schema(description = "Preço do produto, em reais", example = "249.90")
        BigDecimal price
) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }
}
