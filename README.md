# 🔗 Chain of Responsibility — Estudo de Padrão de Projeto

> ⚠️ *The English version of this README is available below. / A versão em inglês deste README está disponível abaixo.*

---

## 🇧🇷 Versão em Português

### O que é o Padrão Chain of Responsibility?

O **Chain of Responsibility** (Cadeia de Responsabilidade) é um padrão de projeto comportamental do catálogo GoF (*Gang of Four*). Seu objetivo é desacoplar o remetente de uma requisição dos seus receptores, permitindo que múltiplos objetos tenham a chance de processar essa requisição — um após o outro, ao longo de uma cadeia.

Cada elo da cadeia decide: **"Eu processo, e paro"**, **"Eu processo, e passo adiante"**, ou simplesmente **"Não sou responsável — passa para o próximo"**. O remetente da requisição não sabe qual elo vai tratá-la, e os elos não conhecem uns aos outros além do seu sucessor imediato.

```
Requisição
    │
    ▼
┌──────────┐    não processou    ┌──────────┐    não processou    ┌──────────┐
│  Elo 1   │ ─────────────────► │  Elo 2   │ ─────────────────► │  Elo 3   │
│ (Handler)│                    │ (Handler)│                    │ (Handler)│
└──────────┘                    └──────────┘                    └──────────┘
      │ processou e encerrou
      ▼
   Resultado
```

**Quando usar:**
- Quando mais de um objeto pode tratar uma requisição e o tratador não é conhecido a priori
- Quando se quer evitar acoplamento entre quem envia e quem processa
- Quando as regras de negócio formam uma sequência de validações ou aprovações ordenadas

**Onde aparece no mundo real:**
- Pipeline de filtros HTTP (Servlet Filters, Spring Security Filter Chain)
- Workflows de aprovação corporativa (compra, crédito, RH)
- Tratamento de exceções em camadas
- Middlewares em frameworks web

---

### 💳 O Exemplo: Fluxo de Aprovação de Crédito Bancário

Este projeto implementa o padrão usando como exemplo um **fluxo de análise e aprovação de crédito em um banco**. A solicitação foi bem simplificada, apenas para estudar o código e o padrão.

#### Os Elos da Cadeia

```
Solicitação de Crédito
        │
        ▼
┌─────────────────────┐
│  Caixa de Banco        │  Possui autoridade pra o crédito a ser aprovado ?
│  (Handler 1)        │  Não → Passa para o próximo. Sim → crédito aprovado
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  Gerente de Banco       │  Possui autoridade pra o crédito a ser aprovado ?
│  (Handler 2)        │  Não → Passa para o próximo. Sim → crédito aprovado
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  Diretor de Banco   │  Possui autoridade pra o crédito a ser aprovado ?
│  (Handler 3)        │  Não → Passa para o próximo. Sim → crédito aprovado
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  CEO do Banco       │  Todas as etapas passaram →
│  (Handler 4)        │  Crédito APROVADO ✅
└─────────────────────┘
```

Cada handler implementa uma interface comum (`AnalisadorCredito`) e mantém uma referência para o próximo elo. O cliente monta a cadeia e dispara a requisição — sem precisar saber quantos elos existem ou qual deles vai tomar a decisão.


```

#### Como Executar

**Pré-requisito:** Java 17+ e IntelliJ IDEA (ou qualquer IDE Java)

```bash
git clone https://github.com/FabricioBSOliveira/chain_of_responsibility_study.git
cd chain_of_responsibility_study
```

Abra o projeto no IntelliJ e execute a classe `Main.java`. Não há dependências externas — é Java puro.

---

### 🧠 O que este Estudo Demonstra

- Aplicação prática de um padrão GoF em um cenário de negócio real
- Uso de interfaces e herança para extensibilidade sem modificação (Princípio Aberto/Fechado — OCP)
- Desacoplamento entre quem solicita e quem processa
- Como adicionar ou remover etapas da cadeia sem alterar o código existente

---

## 🇺🇸 English Version

### What is the Chain of Responsibility Pattern?

**Chain of Responsibility** is a behavioral design pattern from the GoF (*Gang of Four*) catalogue. Its goal is to decouple the sender of a request from its receivers by giving multiple objects the chance to handle it — one after another, along a chain.

Each link in the chain decides: **"I handle this, and stop"**, **"I handle this, and pass it on"**, or simply **"Not my responsibility — pass it to the next one"**. The sender doesn't know which link will handle the request, and each link knows nothing about the others beyond its immediate successor.

```
Request
    │
    ▼
┌──────────┐   did not handle   ┌──────────┐   did not handle   ┌──────────┐
│ Handler 1│ ─────────────────► │ Handler 2│ ─────────────────► │ Handler 3│
└──────────┘                    └──────────┘                    └──────────┘
      │ handled and stopped
      ▼
   Result
```

**When to use it:**
- When more than one object may handle a request and the handler is not known upfront
- When you want to avoid coupling between the sender and the processor
- When business rules form an ordered sequence of validations or approvals

**Where it appears in the real world:**
- HTTP filter pipelines (Servlet Filters, Spring Security Filter Chain)
- Corporate approval workflows (purchases, credit, HR)
- Layered exception handling
- Middleware in web frameworks

---

### 💳 The Example: Bank Credit Approval Flow

This project implements the pattern using a **bank credit analysis and approval workflow** as its domain. The process was simplified because the goal was to understande the pattern and the code.

#### The Chain Links

```
Credit Request
       │
       ▼
┌─────────────────────┐
│  Bank Teller        │  Does the Handler has authority to Approve?
│  (Handler 1)        │  No → pass to successor. Yes → Approve it.
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  Bank Manager       │   Does the Handler has authority to Approve?
│  (Handler 2)        │  No → pass to successor. Yes → Approve it.
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  Bank Director      │   Does the Handler has authority to Approve?
│  (Handler 3)        │  No → pass to successor. Yes → Approve it.
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  Bank CEO           │   Does the Handler has authority to Approve?
│  (Handler 4)        │  Credit APPROVED ✅
└─────────────────────┘
```

Each handler implements a common interface (`CreditAnalyser`) and holds a reference to the next link. The client assembles the chain and fires the request — without knowing how many links exist or which one will make the final decision.


#### How to Run

**Prerequisites:** Java 17+ and IntelliJ IDEA (or any Java IDE)

```bash
git clone https://github.com/FabricioBSOliveira/chain_of_responsibility_study.git
cd chain_of_responsibility_study
```

Open the project in IntelliJ and run the `Main.java` class. No external dependencies — pure Java.

---

### 🧠 What This Study Demonstrates

- Practical application of a GoF pattern in a real business scenario
- Use of interfaces and inheritance for extensibility without modification (Open/Closed Principle — OCP)
- Decoupling between the requester and the processor
- How to add or remove steps from the chain without touching existing code
