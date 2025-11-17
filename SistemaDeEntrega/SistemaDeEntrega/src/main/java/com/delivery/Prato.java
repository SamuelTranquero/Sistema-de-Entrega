package com.delivery;

public class Prato {

    private int id;
    private String nome;
    private double preco;
    private String descricao;

    public Prato(String nome, double preco, String descricao) {
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
    }

    public Prato(int id, String nome, double preco, String descricao) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
    }

    public int getId(){ return id; }
    public String getNome(){ return nome; }
    public double getPreco(){ return preco; }
    public String getDescricao(){ return descricao; }

    @Override
    public String toString() {
        return nome + " - R$" + preco + " (" + descricao + ")";
    }
}
