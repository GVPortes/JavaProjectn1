package com.example.demo;

//Instanciando a classe Produto
public class Produto {
    private String nome;
    private double preco;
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

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public int getEstoque() {
        return estoque;
    }
    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}