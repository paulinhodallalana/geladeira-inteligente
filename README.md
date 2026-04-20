# 🥶 Geladeira Inteligente

A **Geladeira Inteligente** é uma aplicação fullstack desenvolvida para gerenciar alimentos e gerar receitas automaticamente com o uso de Inteligência Artificial.

O sistema permite ao usuário cadastrar, visualizar e remover alimentos armazenados, além de utilizar esses dados para sugerir receitas personalizadas com base nos ingredientes disponíveis na geladeira.

---

## 🚀 Funcionalidades

- ✅ Cadastro de alimentos
- ✅ Listagem de itens armazenados
- ✅ Remoção de alimentos
- ✅ Controle de validade
- ✅ Organização por categorias (ENUM)
- 🤖 Geração automática de receitas com IA
- 🔄 Integração completa entre frontend e backend

---

## 🧠 Integração com Inteligência Artificial

O sistema utiliza uma API de IA para gerar receitas com base nos alimentos cadastrados.

- Os ingredientes são buscados diretamente do banco de dados
- Um prompt é montado dinamicamente
- A IA retorna uma receita personalizada
- Prioriza alimentos próximos do vencimento

---

## 🛠️ Tecnologias Utilizadas

### 🔙 Backend
- Java
- Spring Boot
- WebClient (requisições HTTP)
- JPA / Hibernate
- Banco de dados relacional
- Dotenv (.env) para variáveis de ambiente
- ENUMs para categorização de alimentos

### 🌐 Frontend
- HTML5
- CSS3 (estilização moderna com tema azul)
- JavaScript (Fetch API)

---

## ⚙️ Estrutura do Projeto

### Backend
- **Model** → Representação dos alimentos
- **Repository** → Comunicação com o banco de dados
- **Controller** → Endpoints da aplicação (CRUD + receita)
- **Service** → Regras de negócio e integração com IA
- **Config** → Configuração do WebClient

### Frontend
- Interface simples e funcional
- Integração com API via JavaScript
- Operações:
    - Adicionar alimento
    - Listar alimentos
    - Deletar alimento
    - Gerar receita

---

## 🔌 Integração Frontend + Backend

A comunicação é feita via requisições HTTP:

- `GET /alimentos/listar`
- `POST /alimentos/criar`
- `DELETE /alimentos/deletar/{id}`
- `GET /alimentos/receita`

---

## 🔐 Segurança

- Uso de variáveis de ambiente (.env)
- API Key protegida (não exposta no código)

---

## 🎯 Objetivo do Projeto

- Reduzir o desperdício de alimentos
- Automatizar sugestões de receitas
- Demonstrar integração com IA em aplicações reais
- Praticar desenvolvimento fullstack (backend + frontend)

---

## 💡 Aprendizados

Durante o desenvolvimento foram aplicados conceitos como:

- Arquitetura em camadas
- Consumo de APIs externas
- Integração com IA
- Manipulação de dados no frontend
- Boas práticas com variáveis de ambiente
- Uso de ENUMs para organização de dados

---

## 🧪 Como executar

1. Clonar o repositório
2. Configurar a variável de ambiente:

```bash
GROQ_API_KEY=sua_chave_aqui