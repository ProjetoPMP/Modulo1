# **Módulo 1 – API de Gestão de Cidadãos (Clean Architecture + Spring Boot)**

Este repositório implementa o **Módulo 1** do Projeto Final da disciplina, seguindo rigorosamente os princípios de **Arquitetura Limpa (Clean Architecture)** e boas práticas **SOLID**.

O objetivo do módulo é criar uma **API REST** para gerenciamento de **Citizen (Pessoa)** com operações completas de CRUD, paginação e filtro exclusivo de registros ativos.
Também são integrados serviços de **PostgreSQL**, **Graylog**, **MongoDB** e **OpenSearch** via **Docker Compose**, permitindo testes reais de infraestrutura.

---

## **1. Objetivos do Módulo**

Este módulo atende às exigências da FATEC para P1, implementando:

* CRUD completo de Pessoas
* Retorno **paginado (10 itens / página)**
* Apenas cidadãos **ativos (active = true)** retornam na listagem
* **Soft delete** (não remove fisicamente do banco)
* Aplicação separada em **módulos: `domain/` e `spring/`**
* Banco **PostgreSQL**
* Logging centralizado em **Graylog**
* Arquitetura totalmente desacoplada

---

## **2. Arquitetura do Projeto**

A estrutura adota Clean Architecture, dividida em:

```
modulo1-ed/
 ├── domain/        → Regras de negócio (entidades, interfaces, ports)
 ├── spring/        → Controllers, Services, Persistence, Configs
 ├── docker-compose.yml
 ├── Dockerfile
 └── pom.xml
```

### **2.1. Camadas**

### **a) Camada DOMAIN (Regra de Negócio)**

Responsável por:

* Entidade `Citizen`
* Interface `CitizenRepository`
* Ausência total de dependências externas (não conhece JPA, Banco, Controller, Spring)

### **b) Camada SPRING (Aplicação e Infraestrutura)**

Contém:

* REST Controllers
* Services
* Mapeadores (Assemblers)
* Entidades JPA (`CitizenEntity`)
* Implementação do repositório (`CitizenJpaRepository`)
* Configuração do Graylog

---

## **3. Funcionalidades Implementadas**

### **3.1. Criar cidadão**

* Validação de entrada
* Cidadão sempre criado como `active = true`

### **3.2. Buscar cidadão por ID**

* Exceção caso não exista

### **3.3. Listar cidadãos ativos**

* Paginação fixa: **10 itens por página**

### **3.4. Atualizar cidadão**

### **3.5. Soft Delete**

* Não remove do banco
* Apenas seta `active = false`

---

## **4. Endpoints da API**

Base URL:

```
http://localhost:18080/api/v1/citizens
```

### **4.1 Criar cidadão**

`POST /api/v1/citizens`

**Request Body (JSON)**:

```json
{
  "name": "João da Silva",
  "birthDate": "1990-05-10"
}
```

**Response**:

```json
{
  "id": 1,
  "name": "João da Silva",
  "birthDate": "1990-05-10",
  "active": true
}
```

---

### **4.2 Buscar por ID**

`GET /api/v1/citizens/{id}`

---

### **4.3 Listar ativos paginados**

`GET /api/v1/citizens?page=0`

Retorna **apenas cidadãos ativos**.

---

### **4.4 Atualizar cidadão**

`PUT /api/v1/citizens/{id}`

---

### **4.5 Soft Delete**

`DELETE /api/v1/citizens/{id}`

Retira da lista, mas mantém no banco.

---

## **5. Como Rodar com Docker**

### **5.1 Requisitos**

* Docker
* Docker Compose
* Porta 18080 livre

### **5.2 Subir tudo**

```sh
docker compose up -d --build
```

Serviços inclusos:

| Serviço     | Porta | Descrição              |
| ----------- | ----- | ---------------------- |
| PostgreSQL  | 5436  | Banco principal        |
| OpenSearch  | 19200 | Busca / logs           |
| MongoDB     | 27027 | Dependência do Graylog |
| Graylog     | 19000 | Visualização dos logs  |
| Citizen API | 18080 | Aplicação Spring Boot  |

Acesse o Graylog:

```
http://localhost:19000
```

---

## **6. Estrutura Interna do Projeto**

### **6.1 DOMÍNIO**

```
domain/
 ├── model/
 │    └── Citizen.java
 └── repository/
      └── CitizenRepository.java
```

### **6.2 SPRING**

```
spring/
 ├── api/
 │    ├── controller/
 │    └── dto/
 ├── application/service/
 ├── infrastructure/
 │       ├── config/GraylogConfig.java
 │       ├── mapper/CitizenAssembler.java
 │       └── persistence/
 │             ├── CitizenEntity.java
 │             ├── CitizenJpaRepository.java
 │             └── SpringDataCitizenRepository.java
 └── Modulo1Application.java
```

