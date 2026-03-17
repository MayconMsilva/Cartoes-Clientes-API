# Cartão API

## Descrição do Projeto

Este projeto é uma API REST desenvolvida em Spring Boot para gerenciamento de cartões de crédito e clientes. Permite cadastrar clientes, emitir cartões, realizar compras, consultar faturas, pagar faturas e gerenciar o status dos cartões (bloquear/desbloquear).

## Tecnologias Utilizadas

- **Java**: Versão 17
- **Spring Boot**: Versão 4.0.3
  - Spring Data JPA para persistência de dados
  - Spring Web para APIs REST
  - Spring Validation para validação de dados
- **Banco de Dados**: PostgreSQL
- **Migrações**: Flyway para controle de versão do schema
- **Outros**: Lombok para redução de boilerplate, H2 para testes
- **SpringDoc OpenAPI** - Gera documentação automática da API no formato Swagger/OpenAPI

## Fluxo Completo para Testes

### Cadastrar Clientes
- **POST** `/api/clientes`

### Emitir Cartão
- **POST** `/api/cartoes`

### Realizar Compras
- **POST** `/api/cartoes/compra`

### Consultar Fatura
- **GET** `/api/cartoes/{id}/fatura`

### Pagar Fatura
- **POST** `/api/cartoes/{id}/pagamento`

### Bloquear Cartão
- **PATCH** `/api/cartoes/{id}/status?status=BLOQUEADO`

### Desbloquear Cartão
- **PATCH** `/api/cartoes/{id}/status?status=ATIVO`

### Buscar Clientes
- **GET** `/api/clientes/{id}`
