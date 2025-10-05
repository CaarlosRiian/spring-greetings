# Spring Greetings API

Esta é uma aplicação simples desenvolvida com **Spring Boot**, com o objetivo de praticar a criação de endpoints REST sem a necessidade de banco de dados.

A aplicação possui dois endpoints principais:
- Um que retorna uma mensagem de boas-vindas.
- Outro que retorna uma saudação personalizada com o nome do usuário.

---

## Executar localmente

1. **Pré-requisitos:**
   - Java 21 ou superior instalado
   - Maven instalado
  
---

2. **Clone o repositório:**

```bash
git clone https://github.com/CaarlosRiian/spring-greetings.git
cd spring-greetings
```
---

3. ***Execute a aplicação:***
   Se estiver usando o Maven wrapper (incluído no projeto):
   
   ```./mvnw spring-boot:run```

   Ou com Maven instalado no sistema:
   
   ```mvn spring-boot:run```
   
    A aplicação estará rodando em: ```http://localhost:8080```
---

## Endpoints
   
  ```GET /api/welcome```

  Retorna uma mensagem padrão de boas-vindas:

    Hello World!

  Retorna uma mensagem personalizada com nome informado:
  
  Exemplo:

  ```GET /api/hello/Matheus```

    Saudações Jovem Gafanhoto, meu nome é Matheus, Seja bem vindo ou bem vinda

---

## Tecnologias utilizadas

  - Java 21

  - Spring Boot

  - Maven

