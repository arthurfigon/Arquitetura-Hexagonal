package com.exemplo.hexagonal.application.service;

import com.exemplo.hexagonal.domain.exception.ProductNotFoundException;
import com.exemplo.hexagonal.domain.model.Product;
import com.exemplo.hexagonal.domain.port.in.CreateProductUseCase;
import com.exemplo.hexagonal.domain.port.in.FindProductUseCase;
import com.exemplo.hexagonal.domain.port.out.ProductRepositoryPort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * Camada de aplicação: implementa as portas de entrada (use cases) e
 * orquestra o domínio com as portas de saída. Único ponto onde se aceita
 * uma anotação de framework (@Service) para permitir a injeção de
 * dependência do Spring — o domínio em si permanece 100% agnóstico.
 */
@Service
public class ProductService implements CreateProductUseCase, FindProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public ProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Product create(String name, BigDecimal price) {
        Product product = Product.create(name, price);
        return productRepositoryPort.save(product);
    }

    @Override
    public Product findById(UUID id) {
        return productRepositoryPort.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public List<Product> findAll() {
        return productRepositoryPort.findAll();
    }
}
