# Projeto Final — Programação Orientada a Objetos (POO)

API REST desenvolvida em **Java 21** com **Spring Boot**, **Spring Data JPA** e **MySQL** para o trabalho final da disciplina de Programação Orientada a Objetos (POO).

O trabalho consiste em implementar **N entidades de API com banco de dados**, onde **N** é o tamanho do grupo do Projeto Integrador (PI). Cada integrante ficou responsável por um CRUD completo e independente (sem relacionamentos entre tabelas), todos persistidos no mesmo banco de dados MySQL.

---

## Integrantes do Grupo e Entidades

| Integrante | Entidade | Tabela no MySQL | Rota Base |
| :--- | :--- | :--- | :--- |
| **Khelvin Willian Barbosa Ribeiro** | Fornecedor | `fornecedores` | `/fornecedores` |
| **Luís Felipe Carvalho de Souza** | Cliente | `clientes` | `/clientes` |
| **Vitor Gabriel Dos Reis Glegorio** | Produto | `produtos` | `/produtos` |
| **Vinicius de Souza Salviano** | Material | `materiais` | `/materiais` |

---

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot** (Web MVC, Data JPA, Bean Validation)
- **MySQL** (`mysql-connector-j`)
- **Springdoc OpenAPI / Swagger UI** (`springdoc-openapi-starter-webmvc-ui`)
- **Maven** (com Maven Wrapper `mvnw`)

---

## Estrutura do Projeto

```text
src/main/java/com/pi/projetoFinal/
├── ProjetoFinalApplication.java
├── controller/        # Camada Controller (rotas REST)
│   ├── ClienteController.java
│   ├── FornecedorController.java
│   ├── MaterialController.java
│   └── ProdutoController.java
├── service/           # Camada Service (regras de negócio)
│   ├── ClienteService.java
│   ├── FornecedorService.java
│   ├── MaterialService.java
│   └── ProdutoService.java
├── repository/        # Camada Repository (acesso ao banco via JPA)
│   ├── ClienteRepository.java
│   ├── FornecedorRepository.java
│   ├── MaterialRepository.java
│   └── ProdutoRepository.java
├── model/             # Camada Model (entidades/tabelas do banco)
│   ├── Cliente.java
│   ├── Fornecedor.java
│   ├── Material.java
│   └── Produto.java
├── dto/               # Objetos de entrada/saída (Cliente)
│   ├── ClienteRequest.java
│   └── ClienteResponse.java
└── exception/         # Tratamento global de erros
    └── TratadorDeErros.java
```

---

## Configuração do Banco de Dados (MySQL)

O arquivo `src/main/resources/application.yaml` já está configurado para criar automaticamente o banco `projeto_final` caso ele não exista (`createDatabaseIfNotExist=true`) e gerar/atualizar as 4 tabelas (`ddl-auto: update`).

Antes de executar, ajuste o usuário e a senha do seu MySQL em `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/projeto_final?createDatabaseIfNotExist=true&serverTimezone=America/Sao_Paulo
    username: root
    password: SUA_SENHA_AQUI
```

---

## Como Executar

1. Certifique-se de que o serviço do **MySQL** está rodando na porta `3306`.
2. No diretório `projetoFinal/projetoFinal`, execute:

**Windows (PowerShell / CMD):**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

3. A API ficará disponível em `http://localhost:8080`.
4. A documentação interativa (Swagger UI) pode ser acessada em:
   - `http://localhost:8080/swagger-ui.html`

---

## Endpoints Disponíveis

### 1. Fornecedores (`/fornecedores`)
- `GET /fornecedores` — Lista todos os fornecedores (aceita `?nome=` para filtrar por nome)
- `GET /fornecedores/{id}` — Busca um fornecedor pelo ID
- `POST /fornecedores` — Cadastra um novo fornecedor
- `PUT /fornecedores/{id}` — Atualiza um fornecedor existente
- `DELETE /fornecedores/{id}` — Remove um fornecedor

**Exemplo de JSON (`POST` / `PUT`):**
```json
{
  "nome": "Distribuidora Alfa",
  "email": "contato@alfa.com",
  "telefone": "11999990000"
}
```

### 2. Clientes (`/clientes`)
- `GET /clientes` — Lista todos os clientes
- `GET /clientes/{id}` — Busca um cliente pelo ID
- `POST /clientes` — Cadastra um novo cliente (valida `nome`, `email`, `cpf` com 11 dígitos e `telefone` com 10 ou 11 dígitos)
- `PUT /clientes/{id}` — Atualiza um cliente existente
- `DELETE /clientes/{id}` — Remove um cliente

**Exemplo de JSON (`POST` / `PUT`):**
```json
{
  "nome": "Maria Silva",
  "email": "maria@email.com",
  "cpf": "12345678901",
  "telefone": "11988887777"
}
```

### 3. Produtos (`/produtos`)
- `GET /produtos` — Lista todos os produtos (aceita `?nome=` para filtrar por nome)
- `GET /produtos/{id}` — Busca um produto pelo ID
- `POST /produtos` — Cadastra um novo produto
- `PUT /produtos/{id}` — Atualiza um produto existente
- `DELETE /produtos/{id}` — Remove um produto

**Exemplo de JSON (`POST` / `PUT`):**
```json
{
  "nome": "Camiseta Básica",
  "descricao": "Camiseta 100% algodão tamanho M",
  "preco": 59.90,
  "quantidadeEstoque": 50
}
```

### 4. Materiais (`/materiais`)
- `GET /materiais` — Lista todos os materiais (aceita `?nome=` para filtrar por nome)
- `GET /materiais/{id}` — Busca um material pelo ID
- `POST /materiais` — Cadastra um novo material
- `PUT /materiais/{id}` — Atualiza um material existente
- `DELETE /materiais/{id}` — Remove um material

**Exemplo de JSON (`POST` / `PUT`):**
```json
{
  "nome": "Tecido Algodão",
  "unidadeMedida": "metro",
  "quantidade": 120.5,
  "precoUnitario": 18.50
}
```
