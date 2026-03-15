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

        ArrayList<Produto> listaDeProdutos = new ArrayList<>();

        Produto p1 = new Produto("Notebook", 3000.00, 5);
        Produto p2 = new Produto("Tablet", 4000.00, 5);
        Produto p3 = new Produto("Tablet", 4000.00, 5);
        listaDeProdutos.add(p1);
        listaDeProdutos.add(p2);
        listaDeProdutos.add(p3);


        }

    }
}


