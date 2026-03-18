🛠 HelpDesk API

API REST desenvolvida para gerenciamento de chamados técnicos (Help Desk), permitindo controle de usuários, técnicos e tickets de atendimento.

O sistema permite registrar clientes, abrir chamados, acompanhar status de atendimento e gerenciar o ciclo de vida de um ticket de suporte.

Este projeto foi desenvolvido utilizando Java com Spring Boot, aplicando boas práticas de arquitetura REST, tratamento global de exceções, autenticação baseada em JWT (JSON Web Token) e documentação interativa com Swagger (OpenAPI).



🚀 Tecnologias utilizadas


Java 11+

Spring Boot

Spring Security

JWT (Json Web Token)

Hibernate / JPA

H2 Database

Maven

Bean Validation

REST API

Swagger (OpenAPI 3)



📚 Funcionalidades


👤 Gerenciamento de usuários


Cadastro de clientes

Cadastro de técnicos

Atualização de dados

Listagem de usuários

Busca por ID

Remoção de usuários


🎫 Gerenciamento de chamados

Abertura de chamados

Atualização de status

Atribuição de técnico responsável

Alteração de prioridade

Encerramento de chamados


🔐 Autenticação e segurança

Autenticação com JWT

Rotas protegidas com Spring Security

Controle de acesso por perfis (ADMIN, CLIENTE, TECNICO)



📄 Documentação da API (Swagger)

A API possui documentação interativa utilizando Swagger (OpenAPI).

Após iniciar o projeto, acesse:



👉 http://localhost:8080/swagger-ui/index.html

Com o Swagger é possível:

Visualizar todos os endpoints

Testar requisições diretamente no navegador

Ver exemplos de payloads

Autenticar usando JWT



🔑 Como autenticar no Swagger


Faça login na API:


POST /login


{
  "email": "admin@email.com",
  "senha": "123"
}


Copie o token retornado no header:


Authorization: Bearer SEU_TOKEN


No Swagger:


Clique em Authorize


Insira:


Bearer SEU_TOKEN

Clique em Authorize

Agora você pode testar endpoints protegidos 🔐

⚠ Tratamento global de erros

A API possui um sistema centralizado de tratamento de exceções com:

ObjectNotFoundException

DataIntegrityViolationException

ValidationError



Exemplo de erro padrão:
{
  "timestamp": 1710250000000,
  
  "status": 404,
  
  "error": "Object Not Found",
  
  "message": "Objeto não encontrado",
  
  "path": "/api/chamados/1"
}


Erros de validação:

{
  "timestamp": 1710250000000,
  
  "status": 400,
  
  "error": "Validation Error",
  
  "message": "Erro na validação dos campos",
  
  "path": "/api/clientes",
  
  "errors": [
    {
    
      "fieldName": "email",
      
      "message": "Email inválido"
      
    }
  ]
}


🧱 Arquitetura do projeto


O projeto segue uma arquitetura em camadas:

src/main/java/com/victor/HelpDesk


config
 └── configurações de segurança, CORS e Swagger
 

controller
 └── endpoints da API REST
 

service
 └── regras de negócio
 

repository
 └── acesso ao banco de dados
 

entity
 └── entidades do sistema


dto
 └── objetos de transferência de dados


enums
 └── status, perfis e prioridades


exceptions
 └── tratamento global de erros


security
 └── autenticação JWT


 
🔑 Segurança


A API utiliza JWT (JSON Web Token) para autenticação.


Fluxo:


Usuário realiza login

API gera um token JWT

Token é enviado no header:

Authorization: Bearer SEU_TOKEN

O token é validado a cada requisição



🗄 Banco de dados


Durante o desenvolvimento foi utilizado:

H2 Database (em memória)

Console disponível em:



👉 http://localhost:8080/h2-console

▶ Como executar o projeto

1️⃣ Clonar o repositório

git clone https://github.com/seu-usuario/helpdesk-api.git

2️⃣ Entrar na pasta

cd helpdesk-api

3️⃣ Executar

mvn spring-boot:run


Ou executar pela IDE


📡 Principais endpoints


👤 Clientes

GET    /clientes

GET    /clientes/{id}

POST   /clientes

PUT    /clientes/{id}

DELETE /clientes/{id}


👨‍🔧 Técnicos

GET    /tecnicos

GET    /tecnicos/{id}

POST   /tecnicos

PUT    /tecnicos/{id}

DELETE /tecnicos/{id


🎫 Chamados

GET    /chamados

GET    /chamados/{id}

POST   /chamados

PUT    /chamados/{id}
