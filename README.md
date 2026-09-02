# 🎮 Game Library Management

Uma aplicação Web robusta e responsiva desenvolvida para o gerenciamento de bibliotecas de jogos pessoais. O sistema permite realizar operações completas de CRUD, integrar-se com a API externa da **RAWG** para busca e preenchimento automático de dados, e armazenar todas as informações em um banco de dados MySQL.

---

## 🛠️ Tecnologias Utilizadas

### **Back-End**
* **Java 17** + **Spring Boot 3**
* **Spring Data JPA / Hibernate** (Mapeamento Objeto-Relacional)
* **Bean Validation** (`jakarta.validation`) para validação de dados
* **Maven** para gerenciamento de dependências

### **Front-End**
* **Thymeleaf** (Template Engine)
* **HTML5** + **CSS3** (Tema customizado *Neon Dark* com CSS Grid/Flexbox)
* **JavaScript (ES6+)** + **Fetch API** (Requisições assíncronas)

### **Banco de Dados & Ferramentas**
* **MySQL 8.0**
* **RAWG REST API** (Integração de dados de jogos)
* **Git & GitHub** (Controle de versão)

---

## 🏛️ Arquitetura do Projeto

O projeto segue a arquitetura em camadas padrão do Spring Boot (**MVC**):
