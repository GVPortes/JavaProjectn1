[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/6K_pFrjf)
# Exercício 01 — Programação Orientada a Objetos em Java

Projeto desenvolvido para praticar conceitos fundamentais de **Programação Orientada a Objetos (POO)** utilizando **Java**.

O exercício consiste na modelagem de um pequeno sistema de produtos, categorias e pedidos, aplicando conceitos como encapsulamento, construtores, relacionamento entre classes e uso de coleções.

---

## 📚 Conceitos aplicados

* Encapsulamento
* Construtores
* Relacionamento entre classes
* Uso de `ArrayList`
* Iteração com `for`
* Agregação de objetos
* Tratamento de `null` (edge case)

---

## 🧩 Estrutura do Projeto

O projeto possui três classes principais:

### 📦 Categoria

Representa a categoria de um produto.

**Atributos:**

* `nomeCategoria`
* `descricao`

---

### 🛒 Produto

Representa um produto do sistema.

**Atributos:**

* `nome`
* `preco`
* `estoque`
* `categoria`

**Métodos:**

* `exibirProduto()` → exibe as informações do produto

---

### 📋 Pedido

Representa um pedido contendo vários produtos.

**Atributos:**

* `numeroPedido`
* `data`
* `ArrayList<Produto> produtos`

**Métodos:**

* `adicionarProduto()` → adiciona um produto ao pedido
* `calcularTotal()` → calcula e exibe o valor total do pedido

---

## 🔗 Relacionamento entre Classes

Categoria
⬆
Produto
⬆
Pedido

* Um **produto pertence a uma categoria**
* Um **pedido pode possuir vários produtos**

---

## ▶️ Execução

A execução ocorre na classe:

```
DemoApplication.java
```

Ela realiza:

1. Criação de uma categoria
2. Criação de produtos
3. Associação de categoria aos produtos
4. Inserção de produtos em uma lista
5. Percorrimento da lista com `for`
6. Criação de um pedido
7. Adição de produtos ao pedido
8. Cálculo do total do pedido

---

## 🧪 Edge Case Testado

Um dos produtos foi criado **sem categoria** para verificar se o método `exibirProduto()` lidaria corretamente com valores `null`, evitando `NullPointerException`.

---

## 🛠 Tecnologias utilizadas

* Java
* Spring Boot
* Maven
* IntelliJ IDEA

---

## 👨‍💻 Autor

Gabriel Portes
Estudante de Engenharia de Software
