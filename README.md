# 📚 ForumHub API

API REST de um fórum de discussão desenvolvida com Spring Boot, onde usuários autenticados podem criar, visualizar, atualizar e deletar tópicos.

---

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 4**
- **Spring Security 7** com autenticação JWT
- **Spring Data JPA** + Hibernate
- **MySQL 8**
- **Flyway** para migrations
- **Lombok**
- **Auth0 Java JWT**

---

## 📋 Funcionalidades

- ✅ Cadastro de usuários
- ✅ Autenticação via JWT
- ✅ CRUD completo de tópicos
- ✅ Autor do tópico extraído automaticamente do token JWT
- ✅ Somente o autor pode editar ou deletar seus tópicos
- ✅ Validação de tópicos duplicados (mesmo título e mensagem)
- ✅ Listagem paginada e ordenada por data de criação
- ✅ Tratamento global de erros

---

## ⚙️ Configuração

### Pré-requisitos

- Java 21+
- MySQL 8+
- Maven

### Banco de dados

Crie o banco no MySQL:

```sql
CREATE DATABASE forumhub;
```

### application.properties

Configure o arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

api.security.token.secret=sua-chave-secreta
```

As tabelas são criadas automaticamente pelo Flyway ao subir a aplicação.

---

## 🔑 Autenticação

A API usa **JWT Bearer Token**. Para acessar os endpoints protegidos:

1. Cadastre um usuário em `POST /usuarios`
2. Faça login em `POST /login` e copie o token retornado
3. Nas demais requisições, adicione o header:
```
Authorization: Bearer <seu_token>
```

---

## 📡 Endpoints

### Usuários

| Método | URL | Descrição | Auth |
|--------|-----|-----------|------|
| POST | `/usuarios` | Cadastrar usuário | ❌ |

**Body:**
```json
{
    "login": "usuario@email.com",
    "senha": "123456"
}
```

---

### Autenticação

| Método | URL | Descrição | Auth |
|--------|-----|-----------|------|
| POST | `/login` | Autenticar e receber token | ❌ |

**Body:**
```json
{
    "login": "usuario@email.com",
    "senha": "123456"
}
```

**Resposta:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

### Tópicos

| Método | URL | Descrição | Auth |
|--------|-----|-----------|------|
| POST | `/topicos` | Criar tópico | ✅ |
| GET | `/topicos` | Listar tópicos (paginado) | ✅ |
| GET | `/topicos/{id}` | Detalhar tópico | ✅ |
| PUT | `/topicos/{id}` | Atualizar tópico (somente autor) | ✅ |
| DELETE | `/topicos/{id}` | Deletar tópico (somente autor) | ✅ |

**Body para criar:**
```json
{
    "titulo": "Dúvida sobre Spring Security",
    "mensagem": "Como configurar JWT no Spring Boot?",
    "curso": "JAVA"
}
```

**Body para atualizar (todos os campos opcionais):**
```json
{
    "titulo": "Novo título",
    "mensagem": "Nova mensagem",
    "curso": "PYTHON",
    "status": "SOLUCIONADO"
}
```

---

### Cursos disponíveis

```
JAVA | PYTHON | C | REACT
```

### Status disponíveis

```
ABERTO | SOLUCIONADO | FECHADO
```

---

## 🔒 Segurança

- Senhas armazenadas com **BCrypt**
- Tokens JWT expiram em **2 horas**
- Rotas públicas: `POST /login` e `POST /usuarios`
- Todas as demais rotas exigem token válido
- Operações de edição e exclusão validam se o usuário autenticado é o autor do tópico

---

## 👨‍💻 Autor

Desenvolvido por **Renan Giffoni**
