package com.exemplo.hexagonal.domain;

import com.exemplo.hexagonal.domain.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductTest {

    @Test
    void deveCriarProdutoValido() {
        Product product = Product.create("Teclado", new BigDecimal("199.90"));

        assertThat(product.getId()).isNotNull();
        assertThat(product.getName()).isEqualTo("Teclado");
        assertThat(product.getPrice()).isEqualByComparingTo("199.90");
    }

    @Test
    void naoDeveCriarProdutoComNomeVazio() {
        assertThatThrownBy(() -> Product.create("", BigDecimal.TEN))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoDeveCriarProdutoComPrecoNegativo() {
        assertThatThrownBy(() -> Product.create("Mouse", new BigDecimal("-1")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
