# API da Escola

API RESTful para gestão académica, desenvolvida com **Spring Boot** e **MySQL**, no âmbito da disciplina de Programação VI (ISCED-Huíla, 2026-2027), Ficha Prática 3.

**Autora:** Luísa António Nsingani

## Sobre o projecto

A API permite gerir quatro entidades interligadas: **Professor**, **Disciplina**, **Estudante** e **Classificação**, com operações CRUD completas (criar, listar, actualizar e apagar) através dos verbos HTTP GET, POST, PUT e DELETE.

## Tecnologias

- Java 17
- Spring Boot 4.2.0 (Spring Web, Spring Data JPA, Validation)
- MySQL 8 e Hibernate
- Lombok
- Maven
- VS Code, MySQL Workbench e Git/GitHub

## Arquitectura em camadas

src/main/java/com/escola/api/
├── controller/   # Recebe os pedidos HTTP e devolve as respostas
├── service/      # Regras de negócio e validação das relações
├── repository/   # Acesso à base de dados (Spring Data JPA)
├── model/        # Entidades JPA que representam as tabelas
└── exception/    # Tratamento global de erros (404 e 400)

## Modelo de dados

| Entidade | Campos principais | Relações |
|---|---|---|
| Professor | id, nome, email, especialidade | |
| Disciplina | id, nome, cargaHoraria | pertence a um Professor |
| Estudante | id, nome, matricula, email | |
| Classificacao | id, nota (0 a 20), observacao | liga um Estudante a uma Disciplina |

## Endpoints

| Recurso | Endpoint base | Operações |
|---|---|---|
| Professores | `/api/professores` | GET, GET `/{id}`, POST, PUT `/{id}`, DELETE `/{id}` |
| Disciplinas | `/api/disciplinas` | GET, GET `/{id}`, POST, PUT `/{id}`, DELETE `/{id}` |
| Estudantes | `/api/estudantes` | GET, GET `/{id}`, POST, PUT `/{id}`, DELETE `/{id}` |
| Classificações | `/api/classificacoes` | GET, GET `/{id}`, GET `/estudante/{estudanteId}`, POST, PUT `/{id}`, DELETE `/{id}` |

### Códigos de resposta

- 200 OK: consulta ou actualização com sucesso
- 201 Created: recurso criado
- 204 No Content: recurso apagado
- 400 Bad Request: dados inválidos (por exemplo, nome vazio ou nota fora de 0 a 20)
- 404 Not Found: id inexistente

### Exemplo de pedido

POST /api/professores

json
{
  "nome": "Maria Santos",
  "email": "maria@exemplo.com",
  "especialidade": "Matematica"
}

## Como executar

**Requisitos:** Java 17 ou superior, MySQL em execução e Maven (ou o mvnw incluído).

1. Clonar o repositório:
   bash
   git clone https://github.com/180615-debug/escola-api.git
   cd api
   
2. Criar a base de dados no MySQL:
   sql
   CREATE DATABASE escola_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   
3. Configurar `src/main/resources/application.properties` com o teu utilizador e palavra-passe do MySQL:
   properties
   spring.datasource.url=jdbc:mysql://localhost:3306/escola_db?createDatabaseIfNotExist=true&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=a_tua_senha
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   
   > O ficheiro `application.properties` está no .gitignore para não expor palavras-passe.
4. Arrancar a aplicação:
   bash
   ./mvnw spring-boot:run

   (no Windows PowerShell: .\mvnw spring-boot:run)

A API fica disponível em http://localhost:8080.

## Como foi testada

Os testes foram feitos com pedidos HTTP (PowerShell Invoke-RestMethod e Thunder Client), confirmando a criação de registos nas quatro entidades, a actualização, a listagem, a eliminação e as respostas de erro 404 e 400.

## Possíveis evoluções

- Uso de DTOs em vez de expor directamente as entidades
- Testes automatizados (JUnit e Mockito)
- Documentação com OpenAPI/Swagger
- Autenticação com Spring Security e JWT
