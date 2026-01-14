# Blood Bank System

Sistema de análise de candidatos a doadores de sangue desenvolvido em Java 21 com Spring Boot 3.2, seguindo os princípios de **Clean Architecture**.

## 📋 Descrição

A aplicação processa dados de candidatos a doadores de sangue fornecidos em formato JSON e fornece análises detalhadas sobre:

- Quantidade de candidatos por estado
- IMC médio por faixa etária
- Percentual de obesos por gênero
- Média de idade por tipo sanguíneo
- Quantidade de possíveis doadores para cada tipo sanguíneo receptor

## 🏗️ Arquitetura Clean

O projeto segue os princípios de Clean Architecture com as seguintes camadas:

```
src/main/java/com/wktechnology/bloodbank/
├── domain/              # Entidades e DTOs
│   ├── entity/         # Entidades JPA (Candidate)
│   └── dto/            # Data Transfer Objects
├── application/        # Casos de uso e serviços
│   └── service/        # Lógica de negócio
├── infrastructure/     # Adaptadores e configurações
│   ├── repository/     # Repositórios JPA
│   └── config/         # Configurações da aplicação
└── presentation/       # Controllers REST
    └── controller/     # Endpoints da API
```

## 🛠️ Tecnologias

- **Java**: 21 (LTS)
- **Spring Boot**: 3.2.1
- **Spring Data JPA**: ORM com Hibernate
- **H2 Database**: Banco de dados em memória para testes
- **Lombok**: Redução de boilerplate
- **JUnit 5**: Framework de testes
- **Mockito**: Mocking para testes unitários
- **Maven**: Gerenciador de dependências

## 📦 Dependências Principais

```xml
- spring-boot-starter-web: REST API
- spring-boot-starter-data-jpa: Persistência
- h2: Banco de dados em memória
- lombok: Redução de código
- junit-jupiter: Testes
- mockito: Mocking
```

## 🚀 Como Executar

### Pré-requisitos

- Java 21 ou superior
- Maven 3.6+

### Build e Testes

```bash
# Compilar o projeto
mvn clean compile

# Executar todos os testes
mvn test

# Build completo (compile + test + package)
mvn clean package
```

### Executar a Aplicação

```bash
# Usando Maven
mvn spring-boot:run

# Ou executar o JAR gerado
java -jar target/blood-bank-system-1.0.0.jar
```

A aplicação estará disponível em `http://localhost:8080`

## 📡 Endpoints da API

### Análise Completa

```
GET /api/v1/analysis/complete
```

Retorna análise completa com todos os dados agregados.

### Candidatos por Estado

```
GET /api/v1/analysis/candidates-by-state
```

Retorna contagem de candidatos por estado.

### IMC Médio por Faixa Etária

```
GET /api/v1/analysis/average-bmi-by-age
```

Retorna IMC médio agrupado por faixa etária (0-10, 11-20, etc).

### Obesidade por Gênero

```
GET /api/v1/analysis/obesity-by-gender
```

Retorna percentual de obesos por gênero.

### Idade Média por Tipo Sanguíneo

```
GET /api/v1/analysis/average-age-by-blood-type
```

Retorna idade média agrupada por tipo sanguíneo.

### Doadores Possíveis por Tipo Sanguíneo

```
GET /api/v1/analysis/possible-donors-by-blood-type
```

Retorna quantidade de possíveis doadores para cada tipo sanguíneo receptor.

### Gerenciamento de Candidatos

```
GET    /api/v1/candidates              # Listar todos
GET    /api/v1/candidates/{id}         # Obter por ID
GET    /api/v1/candidates/cpf/{cpf}    # Obter por CPF
POST   /api/v1/candidates              # Criar novo
PUT    /api/v1/candidates/{id}         # Atualizar
DELETE /api/v1/candidates/{id}         # Deletar
```

## 🧪 Testes

O projeto inclui **44 testes unitários** com cobertura completa:

- **CandidateTest** (12 testes): Validação de cálculos de BMI, idade, elegibilidade
- **CandidateAnalysisServiceTest** (7 testes): Testes de análise de dados
- **CandidateServiceTest** (10 testes): Testes de CRUD e conversão de DTOs
- **AnalysisControllerTest** (6 testes): Testes dos endpoints de análise
- **CandidateControllerTest** (9 testes): Testes dos endpoints de candidatos

### Executar Testes

```bash
# Todos os testes
mvn test

# Teste específico
mvn test -Dtest=CandidateTest

# Com relatório de cobertura
mvn test jacoco:report
```

## 📊 Estrutura de Dados

### Candidate Entity

```java
- id: Long (PK)
- nome: String
- cpf: String (Unique)
- rg: String
- data_nasc: LocalDate
- sexo: String
- mae: String
- pai: String
- email: String
- cep: String
- endereco: String
- numero: Integer
- bairro: String
- cidade: String
- estado: String
- telefone_fixo: String
- celular: String
- altura: Double
- peso: Double
- tipo_sanguineo: String
```

### Métodos Calculados

- `calculateBMI()`: IMC = peso / (altura²)
- `isObese()`: BMI > 30
- `calculateAge()`: Idade em anos
- `isEligibleToDonate()`: Idade 16-69 e peso >= 50kg

## 🩸 Compatibilidade de Tipos Sanguíneos

| Receptor | Pode Receber De |
|----------|-----------------|
| A+       | A+, A-, O+, O-  |
| A-       | A-, O-          |
| B+       | B+, B-, O+, O-  |
| B-       | B-, O-          |
| AB+      | Todos (Universal) |
| AB-      | A-, B-, AB-, O- |
| O+       | O+, O-          |
| O-       | O- (Universal Donor) |

## 📝 Configuração

### application.yml

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    driverClassName: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: false
  h2:
    console:
      enabled: true
      path: /h2-console

server:
  port: 8080
```

## 🔒 Boas Práticas Implementadas

✅ **Clean Architecture**: Separação clara de responsabilidades
✅ **SOLID Principles**: Aplicação de princípios de design
✅ **DTOs**: Transferência segura de dados
✅ **Transactional**: Gerenciamento de transações
✅ **Logging**: Logs estruturados com SLF4J
✅ **Error Handling**: Tratamento apropriado de exceções
✅ **Testes Unitários**: Cobertura completa com Mockito
✅ **Documentation**: JavaDoc em todas as classes públicas
✅ **Immutability**: Uso de records e builders
✅ **Dependency Injection**: IoC com Spring

## 📚 Recursos Adicionais

- **H2 Console**: http://localhost:8080/h2-console
- **Spring Boot Docs**: https://spring.io/projects/spring-boot
- **Clean Architecture**: https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html

## 👨‍💼 Autor

Desenvolvido como solução para o teste técnico da WK Technology.

## 📄 Licença

MIT License - Veja LICENSE para detalhes.

---

**Versão**: 1.0.0  
**Data**: Janeiro 2026  
**Java**: 21  
**Spring Boot**: 3.2.1
