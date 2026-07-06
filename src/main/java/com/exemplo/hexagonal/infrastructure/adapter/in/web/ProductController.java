package com.exemplo.hexagonal.infrastructure.adapter.in.web;

import com.exemplo.hexagonal.domain.model.Product;
import com.exemplo.hexagonal.domain.port.in.CreateProductUseCase;
import com.exemplo.hexagonal.domain.port.in.FindProductUseCase;
import com.exemplo.hexagonal.infrastructure.adapter.in.web.dto.CreateProductRequest;
import com.exemplo.hexagonal.infrastructure.adapter.in.web.dto.ErrorResponse;
import com.exemplo.hexagonal.infrastructure.adapter.in.web.dto.ProductResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

/**
 * Adaptador de entrada (driving adapter): traduz requisições HTTP em
 * chamadas às portas de entrada (use cases). Não contém regra de negócio.
 */
@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Cadastro e consulta de produtos")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final FindProductUseCase findProductUseCase;

    public ProductController(CreateProductUseCase createProductUseCase,
                              FindProductUseCase findProductUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.findProductUseCase = findProductUseCase;
    }

    @PostMapping
    @Operation(summary = "Cria um produto", description = "Cadastra um novo produto a partir de nome e preço.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Produto criado",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (nome vazio ou preço negativo)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        Product product = createProductUseCase.create(request.name(), request.price());
        ProductResponse response = ProductResponse.from(product);
        return ResponseEntity.created(URI.create("/api/products/" + response.id())).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um produto por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto encontrado",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ProductResponse> findById(
            @Parameter(description = "Identificador do produto", example = "6a36d3d0-4661-4ef9-8ea5-607a0df96662")
            @PathVariable UUID id) {
        Product product = findProductUseCase.findById(id);
        return ResponseEntity.ok(ProductResponse.from(product));
    }

    @GetMapping
    @Operation(summary = "Lista todos os produtos")
    @ApiResponse(responseCode = "200", description = "Lista de produtos",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class))))
    public ResponseEntity<List<ProductResponse>> findAll() {
        List<ProductResponse> products = findProductUseCase.findAll().stream()
                .map(ProductResponse::from)
                .toList();
        return ResponseEntity.ok(products);
    }
}
