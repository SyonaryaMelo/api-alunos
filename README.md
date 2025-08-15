# 📚 API de Alunos

API REST desenvolvida em **Java** com **Spring Boot** para gerenciar informações de alunos, permitindo operações de cadastro e listagem.  
O projeto utiliza **Spring Data JPA** para integração com o banco de dados **PostgreSQL**.

---

## 🚀 Funcionalidades

- **Listar alunos** (GET `/alunos`)
- **Adicionar aluno** (POST `/alunos` com JSON no corpo da requisição)
- Persistência de dados usando **PostgreSQL**
- Mapeamento de entidades com **JPA/Hibernate**

---

## 🛠 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Hibernate**

---

## 📂 Estrutura do Projeto
Use **três crases** (\`\`\`) para criar um bloco de código, assim a formatação será preservada:

```text
api-alunos
│── src/main/java/com/syonarya/api_alunos
│   ├── ApiAlunosApplication.java       # Classe principal
│   ├── model/Aluno.java                 # Entidade JPA
│   ├── repository/AlunoRepository.java  # Interface de acesso ao BD
│   ├── controller/AlunoController.java  # Endpoints REST
│
│── src/main/resources
│   ├── application.properties           # Configurações da aplicação
│
└── pom.xml                              # Dependências Maven

```

---


## ⚙ Configuração do Banco de Dados
```

spring.application.name=api-alunos

# Configuração Banco de Dados
spring.datasource.url=jdbc:postgresql://localhost:5432/alunos
spring.datasource.username=postgres
spring.datasource.password=1234
spring.datasource.driver-class-name=org.postgresql.Driver

# Configuração JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Opcional - Timezone padrão do Hibernate
spring.jpa.properties.hibernate.jdbc.time_zone=UTC

