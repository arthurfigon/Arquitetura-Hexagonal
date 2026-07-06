# Modelo Hexagonal

Esqueleto de projeto Java seguindo a **Arquitetura Hexagonal** (Ports & Adapters),
com um exemplo funcional (CRUD simples de `Product`) para ilustrar cada camada.

## Stack

- **Java 21** (LTS)
- **Spring Boot 3.3.5** (Web, Data JPA, Validation, Actuator)
- **Maven**
- **H2** (banco em memória, para rodar o exemplo sem configurar infraestrutura)
- **springdoc-openapi** (Swagger UI em `/swagger-ui.html`)
- **JUnit 5 + Mockito + AssertJ** (testes unitários)
- **ArchUnit** (testes que impedem violação das regras da arquitetura)

## Estrutura de pacotes

```
com.exemplo.hexagonal
├── domain                     # Núcleo da aplicação — zero dependências externas
│   ├── model                  # Entidades e regras de negócio
│   ├── exception              # Exceções de domínio
│   └── port
│       ├── in                 # Casos de uso (o que a aplicação oferece)
│       └── out                # Dependências externas que o domínio precisa
│
├── application
│   └── service                 # Implementação dos casos de uso (orquestração)
│
└── infrastructure
    ├── adapter
    │   ├── in
    │   │   └── web             # Controllers REST, DTOs, exception handler
    │   └── out
    │       └── persistence     # Entidades JPA, repositórios Spring Data, adapter
    └── config                  # Configurações específicas de framework
```

### Regra de dependência

`infrastructure` → `application` → `domain`

O `domain` nunca conhece `application` nem `infrastructure`. A comunicação
entre as camadas externas e o domínio acontece **somente** através das
interfaces em `domain.port.in` (casos de uso) e `domain.port.out`
(dependências externas, ex.: persistência).

Essas regras são validadas automaticamente pelo teste
`HexagonalArchitectureTest` (ArchUnit) — qualquer violação quebra o build.

## Como rodar

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. Endpoints de exemplo:

- `POST /api/products` — cria um produto (`{"name": "Teclado", "price": 199.90}`)
- `GET /api/products` — lista produtos
- `GET /api/products/{id}` — busca por id
- `GET /swagger-ui.html` — documentação interativa
- `GET /actuator/health` — health check
- `GET /h2-console` — console do banco em memória

## Como testar

```bash
./mvnw test
```

## Adicionando um novo caso de uso

1. Defina a interface em `domain.port.in`.
2. Se precisar de algo externo (banco, fila, API), defina a interface em `domain.port.out`.
3. Implemente a lógica em `application.service`, chamando o domínio e as portas de saída.
4. Implemente o adaptador de saída em `infrastructure.adapter.out` (se necessário).
5. Exponha via adaptador de entrada em `infrastructure.adapter.in` (REST, mensageria, CLI, etc.).
