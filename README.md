# 🚀 CRUD SOLID com Java 21, Spring Boot e H2

## 📋 Descrição

API REST para gerenciamento de **produtos**, construída com foco nos princípios **SOLID** e **Design Patterns**.  
Utiliza Java 21, Spring Boot, banco de dados em memória H2 e validação via Bean Validation.  
Conta com tratamento global de exceções e cobertura completa de testes.

---

## 🛠️ Tecnologias Utilizadas

- Java 21  
- Spring Boot (Web, Data JPA, Validation)  
- Banco H2 (in-memory)  
- Maven  
- Jakarta Bean Validation (`@NotBlank`, `@NotNull`, etc)  
- JUnit 5 + Mockito (Testes unitários)  
- Spring Boot Test + MockMvc (Testes controller)  
- WebTestClient (Testes de integração)  
- Jacoco (Cobertura de testes)  
- Design Patterns: DTO, Mapper, Factory, Service, Repository  
- Princípios SOLID aplicados  

---

## 🏗️ Arquitetura & Organização

- **Controller**: Ponto de entrada REST, usando `@Valid` para validação automática  
- **Service**: Lógica de negócio e regras da aplicação  
- **Repository**: Acesso ao banco via Spring Data JPA  
- **Entity**: Modelo da tabela `Produto`  
- **DTOs**: Objetos de transferência para requests e responses  
- **Mapper**: Converte Entity ↔ DTO  
- **Factory**: Cria instâncias de entidades a partir dos DTOs  
- **GlobalExceptionHandler**: Tratamento centralizado de exceções  

## ⚙️ Funcionalidades

- CRUD completo de produtos (`/api/produtos`)  
  - Criar  
  - Listar  
  - Buscar por ID  
  - Atualizar  
  - Deletar  
- Validação automática das requisições  
- Tratamento global de erros com mensagens claras  

## 💡 Conceitos SOLID e Design Patterns aplicados

### SOLID

- **S (Single Responsibility):** Cada classe tem responsabilidade única  
- **O (Open/Closed):** Código aberto para extensão, fechado para modificação  
- **L (Liskov Substitution):** Interfaces permitem substituição sem impacto  
- **I (Interface Segregation):** Interfaces específicas e enxutas  
- **D (Dependency Inversion):** Dependência

  ### Design Patterns

- **DTO:** Transferência segura e limpa de dados  
- **Mapper:** Centraliza conversões entre Entity e DTO  
- **Factory:** Cria objetos de forma controlada  
- **Repository:** Abstrai acesso a dados  
- **Service:** Contém regras e lógica de negócio  
- **Exception Handling:** Tratamento global centralizado de exceções

  ## ✅ Testes

- Testes unitários para `ProdutoServiceImpl` com Mockito  
- Testes unitários para `ProdutoController` com `@WebMvcTest` e `MockMvc`  
- Testes de integração com banco H2 e `@SpringBootTest`  
- Cobertura gerada pelo Jacoco

  📌 Observações finais
Arquitetura modular, extensível e aderente a boas práticas

Banco H2 facilita desenvolvimento e testes locais

Validação e tratamento de erros melhoram qualidade da API

Testes automatizados aumentam confiança e facilitam manutenção
