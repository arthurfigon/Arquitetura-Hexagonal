package com.exemplo.hexagonal.domain.port.in;

import com.exemplo.hexagonal.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface FindProductUseCase {

    Product findById(UUID id);

    List<Product> findAll();
}
