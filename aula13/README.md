# Aula 13 — API de produtos

Cópia acadêmica adaptada do repositório Aula12CompNuvem-2026, commit 3ef3734. Java 21 e Spring Boot 4.1.1. Inclui quantidade e rotas CRUD. Dados em memória, reiniciam com o processo.

## Execução
Na pasta do projeto, com Maven e Java 21: `mvn spring-boot:run`. Acesse http://localhost:8081.
Docker (configuração preparada, não testada aqui): `docker build -t api-produtos:1.0 .` e `docker run --rm -p 8081:8081 api-produtos:1.0`. Railway: root do projeto, Dockerfile e variável PORT. Nenhum novo deploy efetuado.

Os testes do relatório foram executados localmente com javac/Java 21 e dependências Spring Boot 4.1.1 disponíveis no material A11. Os registros estão em evidencias/. Para repetir, inicie uma instância vazia da API (3 produtos iniciais) e execute `python testar.py`. O script altera apenas essa instância local.
