# LogisticsHub API
API para gestão de pedidos e rastreio de cargas, desenvolvida para a disciplina de Desenvolvimento serviços web 2026.

## Tecnologias
- Java 21
- Spring Boot 3.3.4
- PostgreSQL (via Docker)
- Swagger / OpenAPI 3

## Como rodar
1. Suba o banco de dados:
   `docker-compose up -d`
2. Execute a aplicação:
   `./mvnw spring-boot:run`
3. Acesse a documentação Swagger em:
   `http://localhost:8080/swagger-ui.html`

## Endpoints Principais
### Pedidos
- [cite_start]`POST /api/pedidos`: Cria um novo pedido.
- [cite_start]`GET /api/pedidos`: Lista todos os pedidos.
- [cite_start]`PUT /api/pedidos/{id}/status`: Atualiza status.
- [cite_start]`DELETE /api/pedidos/{id}`: Remove pedido.

### Rastreio
- `POST /api/rastreio`: Registra evento de rastreio.
- `GET /api/rastreio/{pedidoId}`: Consulta histórico.