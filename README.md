# 🏦 JRB Bank System

### Implementação do Strategy Pattern em Java

Este projeto demonstra a aplicação de um **padrão de projeto comportamental (Behavioral Design Pattern)** chamado **Strategy Pattern**, utilizando **Java**.

O sistema simula um **cenário bancário**, onde diferentes tipos de contas possuem **regras diferentes de taxa ou rendimento**, e essas regras podem ser trocadas dinamicamente.

---

# 📚 Sobre o Strategy Pattern

O **Strategy Pattern** permite definir **uma família de algoritmos**, encapsular cada um deles e torná-los intercambiáveis.

Isso permite que o comportamento de um objeto seja **alterado em tempo de execução**, sem modificar o código principal.

📌 Esse padrão é muito utilizado quando existem **várias formas de executar uma mesma operação**.

---

# ❗ Problema

Em um sistema bancário, diferentes tipos de contas possuem regras diferentes:

| Tipo de Conta  | Regra                     |
| -------------- | ------------------------- |
| Conta Corrente | Possui taxa de manutenção |
| Conta Poupança | Possui rendimento         |
| Conta Premium  | Não possui taxa           |

Sem utilizar padrões de projeto, o sistema poderia ficar assim:

```java
if(tipoConta.equals("corrente")){
   calcularTaxa();
}else if(tipoConta.equals("poupanca")){
   calcularRendimento();
}else if(tipoConta.equals("premium")){
   semTaxa();
}
```

Isso gera:

* código difícil de manter
* alto acoplamento
* dificuldade de adicionar novos tipos de conta

---

# ✅ Solução

O **Strategy Pattern** resolve esse problema criando **estratégias diferentes para cada comportamento**.

Cada regra de cálculo vira uma classe separada.

Assim podemos **trocar o comportamento do sistema dinamicamente**.

---

# 🧠 Estrutura do Pattern

```
            TaxStrategy
                │
      ┌─────────┼─────────┐
      │         │         │
ContaCorrente ContaPoupanca ContaPremium
      │
      │
   ContaBancaria (Context)
```

---

# 📂 Estrutura do Projeto

```
JRB
│
└── src
    └── jrb
        ├── TaxStrategy.java
        ├── ContaCorrenteStrategy.java
        ├── ContaPoupancaStrategy.java
        ├── ContaPremiumStrategy.java
        ├── ContaBancaria.java
        └── Main.java
```

---

# ⚙️ Componentes do Strategy Pattern

### Strategy

Interface que define o comportamento.

```
TaxStrategy
```

---

### Concrete Strategies

Implementações da estratégia:

* ContaCorrenteStrategy
* ContaPoupancaStrategy
* ContaPremiumStrategy

Cada classe implementa uma **regra diferente de cálculo**.

---

### Context

Classe responsável por utilizar a estratégia:

```
ContaBancaria
```

Ela pode trocar a estratégia em tempo de execução.

---

# ▶️ Exemplo de Execução

Saída do programa:

```
Conta Corrente
Taxa de manutenção: R$ 20.0

Conta Poupança
Rendimento mensal: R$ 10.0

Conta Premium
Nenhuma taxa aplicada.
```

---

# 🚀 Como Executar o Projeto

### 1️⃣ Clonar o repositório

```
git clone 
```

---

### 2️⃣ Acessar a pasta do projeto

```
cd JRB
```

---

### 3️⃣ Compilar os arquivos

```
javac src/jrb/*.java
```

---

### 4️⃣ Executar o programa

```
java -cp src jrb.Main
```

---

# 🛠 Tecnologias Utilizadas

* Java
* Programação Orientada a Objetos (POO)
* Design Patterns
* Strategy Pattern

---



---



**JRB**

