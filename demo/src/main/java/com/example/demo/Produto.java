package com.example.demo;

//Instanciando a classe Produto
public class Produto {
    private String nome;
    private double preco;
    private int estoque;

//Criando o construtor da classe Produto
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

// Criando o metodo exibirProduto()
    public void exibirProduto(){
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque);
    }

}