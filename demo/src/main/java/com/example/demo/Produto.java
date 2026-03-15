package com.example.demo;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public void exibirProduto(){
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque);
    }

}
