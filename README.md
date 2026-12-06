# FINANCE API – Backend

## Sobre o projeto

O FINANCE API é o backend do aplicativo FINANCE, desenvolvido para gerenciar os dados financeiros dos usuários.

A API disponibiliza serviços para cadastro e autenticação de usuários, gerenciamento de lançamentos financeiros e planejamento de limites mensais.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- PostgreSQL
- Maven

## Funcionalidades

- Cadastro de usuários.
- Autenticação com JWT.
- Consulta dos dados do usuário autenticado.
- Cadastro, consulta, edição e exclusão de lançamentos.
- Cadastro, consulta, edição e exclusão de planejamentos.
- Consulta de planejamento por mês e ano.
- Endpoint de verificação de funcionamento da API.

## Estrutura do projeto

```text
src/main/java/br/com/finance/api/
├── config/
├── controller/
├── dto/
├── entity/
├── repository/
├── security/
├── service/
└── FinanceApiApplication.java
```

## Banco de dados

O projeto utiliza PostgreSQL.

- **Banco de dados:** finance_db
- **Host:** localhost
- **Porta:** 5432

Antes de iniciar a API, é necessário ter o PostgreSQL instalado e o banco `finance_db` criado.

As credenciais devem ser configuradas por meio das variáveis de ambiente:

- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`

Não publique senhas ou chaves secretas no repositório.

## Execução da API

### Requisitos

- Java JDK 21.
- PostgreSQL.
- Maven ou Maven Wrapper.

### Passos

Acesse a pasta do projeto.

Execute os testes:

```powershell
.\mvnw.cmd clean test
```

Inicie a aplicação:

```powershell
.\mvnw.cmd spring-boot:run
```

A API estará disponível em:

`http://localhost:8080/api`

## Segurança

A API utiliza Spring Security e autenticação por JWT para proteger os endpoints que exigem usuário autenticado.

## Testes

Execute os testes automatizados com:

```powershell
.\mvnw.cmd clean test
```

## Aplicativo relacionado

O backend é utilizado pelo aplicativo FINANCE, desenvolvido em Flutter.

Repositório do aplicativo:

https://github.com/kohnryan/finance-mobile

## Objetivo acadêmico

Projeto desenvolvido como parte do curso de Análise e Desenvolvimento de Sistemas da Universidade Luterana do Brasil (ULBRA).

**FINANCE – Controle financeiro simples e inteligente.**
