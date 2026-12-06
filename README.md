FINANCE API – Backend



Sobre o projeto



O FINANCE API é o backend do aplicativo FINANCE, desenvolvido para gerenciar os dados financeiros dos usuários.



A API disponibiliza serviços para cadastro e autenticação de usuários, gerenciamento de lançamentos financeiros e planejamento de limites mensais.



Tecnologias utilizadas



Java 21



Spring Boot



Spring Data JPA



Spring Security



JWT (JSON Web Token)



PostgreSQL



Maven



Funcionalidades



Cadastro de usuários.



Autenticação com JWT.



Consulta dos dados do usuário autenticado.



Cadastro, consulta, edição e exclusão de lançamentos.



Cadastro, consulta, edição e exclusão de planejamentos.



Consulta de planejamento por mês e ano.



Endpoint de verificação de funcionamento da API.



Estrutura do projeto



src/main/java/br/com/finance/api/

├── config/

├── controller/

├── dto/

├── entity/

├── repository/

├── security/

├── service/

├── FinanceApiApplication.java

└── UtilGerarSenha.java



Banco de dados



O projeto utiliza PostgreSQL.



Configuração utilizada no ambiente de desenvolvimento:



Banco de dados: finance\_db



Host: localhost



Porta: 5432



Antes de iniciar a API, é necessário ter o PostgreSQL instalado e o banco finance\_db criado.



As credenciais de conexão devem ser configuradas no arquivo src/main/resources/application.properties.



Não publique senhas ou informações privadas nesse arquivo.



Execução da API



Requisitos



Java JDK 21.



PostgreSQL.



Maven (ou Maven Wrapper).



IDE ou terminal compatível.



Passos



Acesse a pasta do projeto.



Execute os testes:



.\\mvnw.cmd clean test



Inicie a aplicação:



.\\mvnw.cmd spring-boot:run



A API estará disponível em:



http://localhost:8080/api



Segurança



A API utiliza Spring Security e autenticação por JWT para proteger os endpoints que exigem usuário autenticado.



Testes



Os testes automatizados podem ser executados com:



.\\mvnw.cmd clean test



Aplicativo relacionado



O backend é utilizado pelo aplicativo FINANCE, desenvolvido em Flutter.



Objetivo acadêmico



Projeto desenvolvido como parte do curso de Análise e Desenvolvimento de Sistemas da Universidade Luterana do Brasil (ULBRA).



FINANCE – Controle financeiro simples e inteligente.
