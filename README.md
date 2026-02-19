# 🏨 Sistema simples de Hotel - Java 

Projeto simples desenvolvido em **Java** com o objetivo de praticar conceitos fundamentais de Programação Orientada a Objetos (POO).

## 📌 Objetivo

Simular um sistema básico de gerenciamento de quartos de hotel via console, permitindo:

* Cadastro de quartos
* Listagem de quartos
* Reserva de quarto
* Cancelamento de reserva

---

## 🛠 Tecnologias utilizadas

* Java
* Programação Orientada a Objetos (POO)
* Estrutura de repetição (`while`)
* Estrutura de decisão (`switch`, `if/else`)
* ArrayList
* Encapsulamento

---

## 📂 Estrutura do Projeto

### 🔹 Main

Responsável por:

* Exibir o menu do sistema
* Receber as opções do usuário
* Chamar os métodos da classe `Hotel`

### 🔹 Hotel

Responsável por:

* Armazenar a lista de quartos
* Listar quartos cadastrados
* Reservar quarto
* Cancelar reserva

### 🔹 Quarto

Representa a entidade do sistema, contendo:

* Número do quarto
* Tipo (Simples, Duplo ou Luxo)
* Disponibilidade (true/false)

---

## ▶️ Como executar

1. Abrir o projeto em uma IDE (IntelliJ, Eclipse ou VS Code)

2. Executar a classe `Main`

---

## 📖 Funcionalidades

### 1️⃣ Cadastrar quarto

Permite informar:

* Número do quarto
* Tipo do quarto

O quarto é criado como **disponível por padrão**.

### 2️⃣ Listar quartos

Exibe:

* Número
* Tipo
* Status (Disponível / Indisponível)

### 3️⃣ Reservar quarto

Altera o status para indisponível.

### 4️⃣ Cancelar reserva

Altera o status para disponível novamente.

---

## 🎯 Conceitos aplicados

* Encapsulamento
* Manipulação de listas
* Controle de estado de objeto
* Separação de responsabilidades entre classes

---

## 🚀 Próximas melhorias

* Validação para impedir cadastro de número de quarto duplicado
* Melhorar mensagens de retorno ao usuário
* Implementar uso de `enum` para tipo de quarto
* Persistência em arquivo ou banco de dados
* Criar versão com interface gráfica (Swing ou JavaFX)

---

## 👨‍💻 Autor

Desenvolvido por Ricardo Barbosa
Projeto para prática e evolução na transição para desenvolvimento backend com Java.


