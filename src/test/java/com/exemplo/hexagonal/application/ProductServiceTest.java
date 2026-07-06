package com.exemplo.hexagonal.application;

import com.exemplo.hexagonal.application.service.ProductService;
import com.exemplo.hexagonal.domain.exception.ProductNotFoundException;
import com.exemplo.hexagonal.domain.model.Product;
import com.exemplo.hexagonal.domain.port.out.ProductRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Testa a camada de aplicação isoladamente, usando um mock da porta de
 * saída — nenhuma dependência de Spring ou banco de dados é necessária.
 */
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    @Test
    void deveCriarECalvarProduto() {
        ProductService service = new ProductService(productRepositoryPort);
        when(productRepositoryPort.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Product product = service.create("Monitor", new BigDecimal("899.00"));

        assertThat(product.getName()).isEqualTo("Monitor");
        verify(productRepositoryPort).save(any(Product.class));
    }

    @Test
    void deveLancarExcecaoQuandoProdutoNaoEncontrado() {
        ProductService service = new ProductService(productRepositoryPort);
        UUID id = UUID.randomUUID();
        when(productRepositoryPort.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(id))
                .isInstanceOf(ProductNotFoundException.class);
    }
}
