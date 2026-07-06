package com.exemplo.hexagonal.domain.port.out;

import com.exemplo.hexagonal.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Porta de saída (driven port): define o que a aplicação precisa do
 * mundo externo (persistência, neste caso). Implementada por um
 * adaptador de saída na camada de infraestrutura.
 */
public interface ProductRepositoryPort {

    Product save(Product product);

    Optional<Product> findById(UUID id);

    List<Product> findAll();
}
