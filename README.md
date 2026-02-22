# Agendamento API

Este projeto é uma implementação de uma API RESTful para gerenciamento de agendamentos, permitindo criar, listar, atualizar e controlar o estado (conclusão/cancelamento) de compromissos. O sistema inclui validações de regras de negócio, como verificação de disponibilidade de horários e integridade de datas.

## Tecnologias Utilizadas

*   **Java 17**
*   **Spring Boot 3**
*   **Spring Data JPA**
*   **PostgreSQL**
*   **Flyway** (para migrações de banco de dados)
*   **Lombok**
*   **Maven**
*   **Docker**

## Documentação da API

### 1. Criar Agendamento

Cria um novo agendamento no sistema, validando se o horário está disponível.

*   **Rota:** `POST /schedule`
*   **Corpo da Requisição (JSON):**

```json
{
  "title": "Reunião de Projeto",
  "description": "Alinhamento semanal com a equipe.",
  "start": "2026-10-20T14:00:00",
  "end": "2026-10-20T15:00:00",
  "user": "John Doe"
}
```

*   **Resposta:** Retorna os dados do agendamento criado.

### 2. Listar Agendamentos

Retorna uma lista paginada de agendamentos. É possível filtrar pelo status.

*   **Rota:** `GET /schedule`
*   **Parâmetros (Query):**
    *   `page`: Número da página (padrão 0)
    *   `size`: Itens por página (padrão 10)
    *   `status`: Filtro opcional (`AGENDADO`, `CONCLUIDO`, `CANCELADO`)
*   **Exemplo:** `GET /schedule?page=0&size=10&status=AGENDADO`
*   **Resposta:** Retorna uma lista paginada de agendamentos.

### 3. Buscar Agendamento por ID

Recupera os detalhes de um agendamento específico.

*   **Rota:** `GET /schedule/{id}`
*   **Exemplo:** `GET /schedule/550e8400-e29b-41d4-a716-446655440000`
*   **Resposta:** Retorna o objeto do agendamento.

### 4. Atualizar Agendamento

Atualiza as informações de um agendamento existente.

*   **Rota:** `PUT /schedule/{id}`
*   **Corpo da Requisição (JSON):**
*   **Campos Opcionais:** `title`, `description`, `start`, `end`.

```json
{
  "title": "Reunião de Projeto - Atualizada",
  "description": "Nova pauta para a reunião.",
  "user": "John Doe",
  "start": "2024-10-21T14:00:00",
  "end": "2024-10-21T15:00:00"
}
```

*   **Resposta:** Retorna o agendamento atualizado.

### 5. Concluir Agendamento

Altera o status do agendamento para CONCLUIDO.

*   **Rota:** `PATCH /schedule/{id}/conclude`
*   **Resposta:** Retorna o agendamento com o novo status.

### 6. Cancelar Agendamento

Altera o status do agendamento para CANCELADO.

*   **Rota:** `PATCH /schedule/{id}/cancel`
*   **Resposta:** Retorna o agendamento com o novo status.
