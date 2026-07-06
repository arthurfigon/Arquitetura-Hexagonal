package com.exemplo.hexagonal.domain.port.in;

import com.exemplo.hexagonal.domain.model.Product;

import java.math.BigDecimal;

/**
 * Porta de entrada (driving port): define o que o mundo externo
 * pode pedir para a aplicação fazer. Implementada pelo application layer,
 * consumida pelos adaptadores de entrada (ex.: controller REST).
 */
public interface CreateProductUseCase {

    Product create(String name, BigDecimal price);
}
