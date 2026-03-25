# 💰 Cofrinho de Moedas

Aplicação desenvolvida em **Java** que simula um cofrinho digital, permitindo o gerenciamento de moedas e a conversão do valor total para **Real (BRL)**.

Este projeto foi criado com o objetivo de aplicar, na prática, conceitos fundamentais de **Programação Orientada a Objetos (POO)**, com foco em organização, reutilização de código e modelagem de classes.

---

## 🚀 Funcionalidades

- Adição de moedas ao cofrinho
- Remoção de moedas específicas
- Listagem de todas as moedas armazenadas
- Cálculo do valor total convertido para Real (BRL)
- Interface interativa via terminal

---

## 🧠 Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Abstração
- Herança
- Polimorfismo
- Encapsulamento
- Uso de `ArrayList` para armazenamento dinâmico
- Tratamento de exceções

---

## 📁 Estrutura do projeto

```
src/
 ├── App.java
 ├── Cofrinho.java
 └── Moeda.java
```

- **App.java** → Responsável pela execução e interação com o usuário
- **Cofrinho.java** → Gerencia a coleção de moedas
- **Moeda.java** → Classe abstrata que define o comportamento das moedas e suas variações

---

## 🪙 Moedas suportadas

- Real (BRL)
- Dólar (USD)
- Euro (EUR)

---

## 💱 Conversão

Cada tipo de moeda implementa sua própria lógica de conversão para Real (BRL), utilizando valores fixos definidos no código.

> Valores utilizados apenas para fins didáticos.

---

## ▶️ Como executar o projeto

### Pré-requisitos

- Java JDK 8 ou superior
- Variável de ambiente `JAVA_HOME` configurada (recomendado)

---

### 🔧 Compilação e execução

#### ✔️ Linux / macOS

```bash
# Compilar
javac -d bin src/*.java

# Executar
java -cp bin App
```

#### ✔️ Windows (CMD / PowerShell)

```bash
# Compilar
javac -d bin src\*.java

# Executar
java -cp bin App
```

> 💡 Se ocorrer erro ao executar, verifique se você está na raiz do projeto e se a pasta `bin` foi criada corretamente.

---

## 🖥️ Exemplo de uso

```
Escolha uma opção:

1 - Adicionar moeda
2 - Remover moeda
3 - Listar moedas
4 - Converter total para Real
5 - Sair
```

---

## ⚙️ Funcionamento

O sistema armazena as moedas em uma lista dinâmica (`ArrayList`).
Cada moeda é tratada como um objeto independente, permitindo que o cálculo do valor total seja feito utilizando **polimorfismo**, onde cada classe implementa sua própria conversão.

---

## 🎯 Objetivo do projeto

Este projeto tem como foco reforçar conceitos fundamentais de desenvolvimento em Java, especialmente:

- Modelagem de classes
- Reutilização de código
- Separação de responsabilidades
- Organização de um sistema simples orientado a objetos

---

## 👨‍💻 Autor

**Miqueias Eduardo**
