# API RESTFull - Controle de Produtos

## 📌 Objetivo

Projeto desenvolvido utilizando Java + Spring Boot para criação de uma API RESTFull de controle de produtos.

A aplicação permite:

- Cadastrar produtos
- Listar produtos
- Buscar produto por ID
- Atualizar produtos
- Deletar produtos

Atualmente os dados são armazenados em memória utilizando uma lista temporária, sem integração com banco de dados.

Futuramente o projeto receberá integração com MySQL.

---

# 🚀 Tecnologias utilizadas

- Java
- Spring Boot
- Maven
- REST API
- Insomnia
- VS Code

---

# 📂 Estrutura do projeto

```bash
src/main/java/com/teste/exemplo_back
│
├── controller
├── model
├── repository
├── services
```

---

# ▶️ Como executar o projeto

## Pré-requisitos

- Java JDK 17+
- Maven
- VS Code
- Insomnia

---

## Executando

Clone o repositório:

```bash
git clone https://github.com/SEUUSUARIO/exemplo_back.git
```

Entre na pasta:

```bash
cd exemplo_back
```

Execute o projeto:

```bash
./mvnw spring-boot:run
```

ou no Windows:

```bash
mvnw.cmd spring-boot:run
```

---

# 🌐 Endpoints da API

## Buscar todos os produtos

```http
GET /api/produtos
```

---

## Buscar produto por ID

```http
GET /api/produtos/{id}
```

---

## Adicionar produto

```http
POST /api/produtos
```

Exemplo JSON:

```json
{
  "nome": "Chocolate",
  "observacao": "Chocolate ao leite",
  "quantidade": 10,
  "valor": 5.99
}
```

---

## Atualizar produto

```http
PUT /api/produtos/{id}
```

---

## Deletar produto

```http
DELETE /api/produtos/{id}
```

---

# 🧪 Testes

Os testes da API foram realizados utilizando o Insomnia.

---

# 📌 Melhorias futuras

- Integração com MySQL
- JPA/Hibernate
- Swagger/OpenAPI
- Tratamento de exceções
- Validação de dados
- Docker

---

# 👨‍💻 Autor

Wagner Oliveira Dos Santos

Recém-formado em Análise e Desenvolvimento de Sistemas.