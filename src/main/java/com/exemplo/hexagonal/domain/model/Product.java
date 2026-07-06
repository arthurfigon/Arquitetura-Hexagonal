package com.exemplo.hexagonal.domain.model;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

/**
 * Entidade de domínio. Não possui nenhuma dependência de frameworks
 * (sem anotações de JPA, Spring, Jackson, etc.) — regras de negócio
 * vivem aqui e só aqui.
 */
public final class Product {

    private final UUID id;
    private String name;
    private BigDecimal price;

    private Product(UUID id, String name, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public static Product create(String name, BigDecimal price) {
        validateName(name);
        validatePrice(price);
        return new Product(UUID.randomUUID(), name, price);
    }

    public static Product restore(UUID id, String name, BigDecimal price) {
        return new Product(id, name, price);
    }

    public void rename(String newName) {
        validateName(newName);
        this.name = newName;
    }

    public void changePrice(BigDecimal newPrice) {
        validatePrice(newPrice);
        this.price = newPrice;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio");
        }
    }

    private static void validatePrice(BigDecimal price) {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Preço do produto não pode ser negativo");
        }
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product product)) return false;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
