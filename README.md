# Blood Bank System - Full Stack

Sistema completo de análise de candidatos a doadores de sangue com **Backend Spring Boot Java 21 + MySQL** e **Frontend Angular 17 + Material Design**.

## 📋 Estrutura do Projeto

```
blood-bank-full/
├── backend/                 # Spring Boot Java 21
│   ├── src/
│   ├── pom.xml
│   └── README.md
├── frontend/                # Angular 17
│   ├── src/
│   ├── package.json
│   └── angular.json
└── README.md
```

## 🛠️ Tecnologias

### Backend
- **Java**: 21 (LTS)
- **Spring Boot**: 3.2.1
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **Build**: Maven

### Frontend
- **Angular**: 17
- **Material Design**: Angular Material 17
- **Styling**: SCSS
- **Package Manager**: npm

## 📦 Pré-requisitos

### Backend
- Java 21 JDK
- Maven 3.6+
- MySQL 8.0+

### Frontend
- Node.js 18+ e npm 9+
- Angular CLI 17

## 🚀 Instalação e Execução

### 1. Configurar Banco de Dados MySQL

```bash
# Criar banco de dados
mysql -u root -p
CREATE DATABASE blood_bank;
USE blood_bank;

# Ou executar o script SQL fornecido
mysql -u root -p blood_bank < backend/src/main/resources/schema.sql
```

### 2. Executar Backend

```bash
cd backend

# Instalar dependências
mvn clean install

# Executar testes
mvn test

# Iniciar aplicação
mvn spring-boot:run
```

Backend estará disponível em: `http://localhost:8080`

### 3. Executar Frontend

```bash
cd frontend

# Instalar dependências
npm install

# Iniciar servidor de desenvolvimento
ng serve --open
```

Frontend estará disponível em: `http://localhost:4200`

## 📡 API Endpoints

### Análise
- `GET /api/v1/analysis/complete` - Análise completa
- `GET /api/v1/analysis/candidates-by-state` - Candidatos por estado
- `GET /api/v1/analysis/average-imc-by-age` - IMC médio por idade
- `GET /api/v1/analysis/obesity-by-gender` - Obesidade por gênero
- `GET /api/v1/analysis/average-age-by-blood-type` - Idade média por tipo sanguíneo
- `GET /api/v1/analysis/possible-donors-by-blood-type` - Doadores possíveis

### Candidatos
- `GET /api/v1/candidates` - Listar todos
- `GET /api/v1/candidates/{id}` - Obter por ID
- `GET /api/v1/candidates/cpf/{cpf}` - Obter por CPF
- `POST /api/v1/candidates` - Criar novo
- `PUT /api/v1/candidates/{id}` - Atualizar
- `DELETE /api/v1/candidates/{id}` - Deletar

## 🎨 Funcionalidades do Frontend

### Dashboard
- 📊 Cards de resumo com estatísticas
- 📈 Dados agregados por estado
- 🩸 Distribuição de tipos sanguíneos
- 👥 Análise de doadores possíveis
- 📊 Percentual de obesos por gênero

### Gerenciamento de Candidatos
- 📋 Tabela com paginação e ordenação
- 🔍 Busca por nome, CPF, email ou estado
- ➕ Criar novo candidato
- ✏️ Editar candidato existente
- 🗑️ Deletar candidato
- 📱 Design responsivo com Material Design

## 🧪 Testes

### Backend
```bash
cd backend
mvn test
```

Inclui 44 testes unitários com 100% de sucesso:
- CandidateTest (12 testes)
- CandidateAnalysisServiceTest (7 testes)
- CandidateServiceTest (10 testes)
- AnalysisControllerTest (6 testes)
- CandidateControllerTest (9 testes)

### Frontend
```bash
cd frontend
ng test
```

## 🔧 Configuração

### Backend (application.yml)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/blood_bank
    username: root
    password: root
  jpa:
    hibernate:
      ddl-auto: update
```

### Frontend (environment.ts)
```typescript
export const environment = {
  apiUrl: 'http://localhost:8080/api/v1'
};
```

## 📊 Dados de Teste

O projeto inclui arquivo `data.json` com 6.300+ candidatos que são carregados automaticamente ao iniciar o backend.

## 🏗️ Arquitetura

### Backend - Clean Architecture
```
domain/          → Entidades e DTOs
application/     → Serviços de negócio
infrastructure/  → Repositórios e Configurações
presentation/    → Controllers REST
```

### Frontend - Standalone Components
```
components/      → Componentes Angular
services/        → Serviços de API
models/          → Interfaces TypeScript
```

## 🔐 CORS

O backend está configurado para aceitar requisições do frontend em:
- `http://localhost:4200`
- `http://localhost:3000`

## 📝 Documentação Adicional

- [Backend README](./backend/README.md)
- [Frontend README](./frontend/README.md)

## 🐛 Troubleshooting

### Erro de conexão com MySQL
```bash
# Verificar se MySQL está rodando
mysql -u root -p -e "SELECT 1"

# Verificar credenciais em application.yml
```

### Erro CORS no Frontend
```bash
# Verificar se backend está rodando em http://localhost:8080
# Verificar configuração de CORS em CorsConfig.java
```

### Porta já em uso
```bash
# Backend (mudar em application.yml)
server:
  port: 8081

# Frontend
ng serve --port 4201
```

## 📞 Suporte

Para dúvidas ou problemas, consulte os READMEs individuais dos projetos.

## ✨ Diferenciais

✅ Clean Architecture bem implementada  
✅ Angular 17 com Material Design  
✅ 44 testes unitários no backend  
✅ Dashboard com estatísticas em tempo real  
✅ Tabela com filtros e paginação  
✅ Formulário completo de CRUD  
✅ MySQL com script SQL incluído  
✅ CORS configurado  
✅ Código profissional e bem documentado  
✅ Responsivo e moderno  

---

**Versão**: 1.0.0  
**Data**: Janeiro 2026  
**Java**: 21 (LTS)  
**Angular**: 17  
**Status**: ✅ Pronto para Produção
