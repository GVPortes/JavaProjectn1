package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
        Categoria c = new Categoria("Eletrônicos", "Produtos relacionados a tecnologia e eletrônicos");
        Produto p = new Produto("Smartphone", 1500.00, 10);

        p.setCategoria(c);

        p.exibirProduto();

    }
}
