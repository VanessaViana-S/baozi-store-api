# Baozi Store — API REST

Projeto acadêmico desenvolvido para a disciplina de Desenvolvimento Web Back-End da UNINTER.

A Baozi Store é uma API REST desenvolvida com Java e Spring Boot para gerenciamento de clientes, produtos e pedidos, utilizando banco de dados relacional em memória.

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- IntelliJ IDEA
- Postman

## Arquitetura do projeto

O projeto está organizado em três camadas principais:

- **Controller:** responsável por receber e processar as requisições HTTP.
- **Model:** representa as entidades do sistema.
- **Repository:** responsável pelo acesso e persistência dos dados utilizando Spring Data JPA.

### Estrutura de diretórios

```text
BaoziStore/
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/baozi/store/
│       │       ├── controller/
│       │       ├── model/
│       │       ├── repository/
│       │       └── BaoziStoreApplication.java
│       └── resources/
│           └── application.properties
├── postman/
│   └── Baozi-Store.postman_collection.json
├── pom.xml
├── README.md
└── diagrama_caso_uso.png
```

## Funcionalidades

### Clientes
- Cadastrar clientes.
- Listar clientes.
- Buscar cliente por ID.
- Excluir clientes.

### Produtos
- Cadastrar produtos.
- Listar produtos.
- Buscar produto por ID.
- Excluir produtos.

### Pedidos
- Cadastrar pedidos vinculados a clientes e produtos.
- Listar pedidos.
- Buscar pedido por ID.
- Excluir pedidos.

## Endpoints da API

A API disponibiliza os seguintes recursos:

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Buscar cliente por ID |
| DELETE | /clientes/{id} | Excluir cliente |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Buscar produto por ID |
| DELETE | /produtos/{id} | Excluir produto |
| POST | /pedidos | Cadastrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Buscar pedido por ID |
| DELETE | /pedidos/{id} | Excluir pedido |

## Como executar o projeto

### Pré-requisitos

- JDK 21 ou superior.
- IntelliJ IDEA.
- Maven (ou Maven Wrapper, se disponível).

### Execução

1. Clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Aguarde o carregamento das dependências Maven.
4. Execute a classe `BaoziStoreApplication.java`.
5. A API estará disponível em:

`http://localhost:8080`

## Banco de dados H2

O projeto utiliza o H2 Database em modo memória.

**Acesso ao console:**

`http://localhost:8080/h2-console`

Configurações:

- JDBC URL: `jdbc:h2:mem:baozidb`
- User: `sa`
- Password: vazio

**Importante:** por utilizar banco em memória, os registros são reiniciados quando a aplicação é encerrada.

## Exemplos de requisições

### Cadastro de cliente

POST `/clientes`

```json
{
  "nome": "Cliente Teste",
  "clienteDesde": "2026-11-29"
}
```

### Cadastro de produto

POST `/produtos`

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.50,
  "estoque": true
}
```

### Cadastro de pedido

POST `/pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

Para cadastrar um pedido, é necessário que o cliente e o produto já estejam cadastrados.

## Testes da API

Os endpoints foram testados utilizando o Postman, com validação das operações de cadastro, consulta e exclusão.

A coleção de requisições está disponível na pasta `postman` do projeto.

## Observação acadêmica

Projeto desenvolvido como atividade prática de Desenvolvimento Web Back-End, com aplicação dos conceitos de API REST, Spring Boot, persistência de dados com JPA e integração com banco de dados H2.