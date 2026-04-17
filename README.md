# API de Mensagens

Esta é uma API REST, construída com Spring Boot, para criar e consultar mensagens.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3**
- **Spring Web**: Para criação de endpoints REST.
- **Spring Data JPA**: Para persistência de dados.
- **H2 Database**: Banco de dados em memória para desenvolvimento e testes.
- **Lombok**: Para reduzir código boilerplate (como getters, setters e construtores).
- **Maven**: Para gerenciamento de dependências e build do projeto.

---

## Como Executar a Aplicação

1.  **Pré-requisitos**:
    -   Ter o Java 21 (ou superior) instalado.
    -   Ter o Maven instalado.

2.  **Clone o repositório**:
```bash
    git clone <url-do-seu-repositorio>
    cd mensagem-
```

3.  **Execute o projeto**:
    Use o Maven Wrapper para iniciar a aplicação.
```bash
    ./mvnw spring-boot:run
```

4.  **Acesso**:
    A aplicação estará disponível em `http://localhost:8080`. O banco de dados H2 é inicializado com uma mensagem de teste.

---

## Endpoints da API

A URL base para todos os endpoints é `http://localhost:8080/messages`.

### 1. Criar uma nova mensagem

Cria e persiste uma nova mensagem no banco de dados.

- **Método**: `POST`
- **URL**: `/messages`
- **Corpo da Requisição** (Request Body):
```json
  {
    "conteudo": "Este é o conteúdo da minha nova mensagem!",
    "remetente": "Serviço de Mensagens"
  }
```

- **Resposta de Sucesso (201 Created)**:
  Retorna a mensagem criada com o ID e os campos gerados pelo sistema (`dataEnvio` e `status`), além de um cabeçalho `Location` com a URL para acessar o novo recurso.
```json
  {
      "id": 2,
      "conteudo": "Este é o conteúdo da minha nova mensagem!",
      "remetente": "Serviço de Mensagens",
      "dataEnvio": "2023-10-27T18:45:00.123456",
      "status": "ENVIADO"
  }
```

### 2. Buscar uma mensagem por ID

Recupera os detalhes de uma mensagem específica a partir do seu ID.

- **Método**: `GET`
- **URL**: `/messages/{id}`

- **Exemplo de Uso**: `http://localhost:8080/messages/1`

- **Resposta de Sucesso (200 OK)**:
```json
  {
      "id": 1,
      "conteudo": "Este é um conteúdo de teste!",
      "remetente": "Serviço de Mensagens",
      "dataEnvio": "2023-10-27T18:40:00.987654",
      "status": "ENVIADO"
  }
```

- **Resposta de Erro (404 Not Found)**:
  Caso o ID informado não exista no banco de dados, a API retornará o status 404 com a seguinte mensagem no corpo da resposta:

Nenhuma mensagem com o id 99 foi encontrada em nossa base de dados

---

## Coleção do Postman

Para facilitar os testes da API, o projeto disponibiliza uma coleção do Postman
pronta para uso, localizada na raiz do repositório:

### Como importar

1. Abra o **Postman**.
2. Clique em **Import** (canto superior esquerdo).
3. Selecione o arquivo `Mensagens API.postman_collection.json`.
4. A coleção **Mensagens API** aparecerá no painel lateral com as requisições já configuradas.

### Requisições disponíveis

| Nome                   | Método | URL                                   | Descrição                           |
|------------------------|--------|---------------------------------------|-------------------------------------|
| Criar mensagem         | POST   | `http://localhost:8080/messages`      | Cria e persiste uma nova mensagem   |
| Buscar mensagem por ID | GET    | `http://localhost:8080/messages/{id}` | Recupera uma mensagem pelo seu ID   |

> **Pré-requisito**: certifique-se de que a aplicação está em execução em
> `http://localhost:8080` antes de disparar as requisições.