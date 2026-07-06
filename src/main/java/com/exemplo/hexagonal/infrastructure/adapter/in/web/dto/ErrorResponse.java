package com.exemplo.hexagonal.infrastructure.adapter.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Corpo padrão de erro retornado pela API")
public record ErrorResponse(

        @Schema(description = "Momento em que o erro ocorreu", example = "2026-07-03T16:10:37.052545600Z")
        Instant timestamp,

        @Schema(description = "Descrição do erro", example = "price: Preço não pode ser negativo")
        String message
) {
    public static ErrorResponse of(String message) {
        return new ErrorResponse(Instant.now(), message);
    }
}
