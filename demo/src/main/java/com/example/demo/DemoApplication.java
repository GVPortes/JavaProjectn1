package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
        Categoria c = new Categoria("Eletrônicos", "Produtos relacionados a tecnologia e eletrônicos");
        Produto p = new Produto("Smartphone", 1500.00, 10);

        p.setCategoria(c);

        p.exibirProduto();

        ArrayList<Produto> lista = new ArrayList<>();

        Produto p1 = new Produto("Notebook", 3000.00, 5);
        Produto p2 = new Produto("Tablet", 4000.00, 10);
        Produto p3 = new Produto("Teclado", 200.00, 15);
        lista.add(p1);
        lista.add(p2);
        lista.add(p3);
        p1.setCategoria(c);
        // p2.setCategoria(c);   Deixei comentado porque é o edge case, o produto sem categoria.
        // Para ver como se comportará o metodo exibirProduto() sem a categoria, e se o programa irá quebrar ou não.
        p3.setCategoria(c);

        for (Produto produto : lista) {

            produto.exibirProduto();

            System.out.println("-------------------");
        }
        Pedido pedido = new Pedido(3, "2024-06-01");
        pedido.adicionarProduto(p3);
        pedido.adicionarProduto(new Produto ("Mouse", 100.00, 20));
        pedido.calcularTotal();


    }


}


