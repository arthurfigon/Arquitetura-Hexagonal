package com.exemplo.hexagonal.infrastructure.adapter.out.persistence;

import com.exemplo.hexagonal.domain.model.Product;
import org.springframework.stereotype.Component;

@Component
class ProductMapper {

    Product toDomain(ProductEntity entity) {
        return Product.restore(entity.getId(), entity.getName(), entity.getPrice());
    }

    ProductEntity toEntity(Product product) {
        return new ProductEntity(product.getId(), product.getName(), product.getPrice());
    }
}
