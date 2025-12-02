🎬 API de Cadastro de Séries de TV

API REST desenvolvida em Java 17 + Spring Boot para gerenciar séries de TV.
O projeto permite cadastrar, listar, consultar, atualizar e excluir séries, com validações e persistência em banco relacional (H2).

🚀 Tecnologias Utilizadas

Java 17

Spring Boot 3

Spring Web

Spring Data JPA

H2 Database

Bean Validation (Jakarta)

Maven

📚 Funcionalidades da API

A aplicação permite:

📌 Listar séries com paginação

🔍 Buscar série por ID

➕ Cadastrar novas séries

✏️ Atualizar séries existentes

❌ Excluir séries

Cada série possui:

Nome

Gênero

Ano de lançamento

Quantidade de temporadas

Classificação indicativa (Livre, 12+, 16+, 18+)

✔️ Validações Implementadas

Nome e gênero obrigatórios

Ano ≥ 1900

Temporadas > 0

Classificação deve ser: Livre, 12+, 16+ ou 18+

🌐 Endpoints Principais
📌 Listar séries
GET /series

🔍 Buscar por ID
GET /series/{id}

➕ Criar série
POST /series

Exemplo:

{
"nome": "Breaking Bad",
"genero": "Drama",
"anoLancamento": 2008,
"quantidadeTemporadas": 5,
"classificacaoIndicativa": "16+"
}

✏️ Atualizar série
PUT /series/{id}

❌ Remover série
DELETE /series/{id}

🗄 Acessar banco H2

Acesse:

👉 http://localhost:8080/h2-console

Credenciais:

JDBC URL: jdbc:h2:mem:seriesdb
User: sa
Password: (vazio)

▶️ Como Executar
mvn spring-boot:run

A aplicação ficará disponível em:

👉 http://localhost:8080
