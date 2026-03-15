package com.example.demo;

public class Categoria {
    private String nomeCategoria;
    private String descricao;

    public Categoria(String nomeCategoria, String descricao) {
        this.nomeCategoria = nomeCategoria;
        this.descricao = descricao;
    }
    public String getNomeCategoria() {
        return nomeCategoria;
    }
    public String getDescricao() {
        return descricao;
    }
}
