package com.example.demo;

import java.util.ArrayList;

public class Pedido {
    private int numeroPedido;
    private String dataPedido;
    private ArrayList<Produto> produtos;

    public Pedido (int numeroPedido, String dataPedido){
        this.numeroPedido = numeroPedido;
        this.dataPedido = dataPedido;
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto){
        produtos.add(produto);
    }

    public void calcularTotal(){

        double total = 0;

        for (Produto p : produtos) {
            total += p.getPreco();
        }
        System.out.println("Pedido Número: " + numeroPedido);
        System.out.println("Itens do Pedido:");
        for (Produto p : produtos) {
            System.out.println("- " + p.getNome() + ": R$ " + p.getPreco());
        }
        System.out.println("Total do Pedido: R$ " + total);
    }
}
