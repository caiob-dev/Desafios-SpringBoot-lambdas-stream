package br.com.contador.Contador.Streams;

//Você tem uma lista de objetos do tipo Produto, onde cada produto possui os atributos nome (String),
// preco (double) e categoria (String).
// Filtre todos os produtos da categoria "Eletrônicos" com preço menor que R$ 1000,
// ordene-os pelo preço em ordem crescente e colete o resultado em uma nova lista.


public class Produtos {
    private String nome;
    private double preco;
    private String categoria;

    public Produtos(String nome, double preco, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", categoria='" + categoria + '\'' +
                '}';
    }
}