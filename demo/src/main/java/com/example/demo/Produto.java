package com.example.demo;

import lombok.Getter;
import lombok.Setter;

//Instanciando a classe Produto
@Setter
public class Produto {
    @Getter
    private String nome;
    @Getter
    private double preco;
    @Getter
    private int estoque;
    private Categoria categoria;

//Criando o construtor da classe Produto
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

// Criando o metodo exibirProduto() para exibir as informações do produto
    public void exibirProduto(){
        System.out.println("Produto: " + nome);

        //Tratando Edge Case (Tomara que o Daves veja essa braba que eu fiz kkkkkkk)
        if(categoria != null) {
            System.out.println("Categoria: " + categoria.getNomeCategoria());
            System.out.println("Descrição da Categoria: " + categoria.getDescricao());
        }
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque);

    }

}