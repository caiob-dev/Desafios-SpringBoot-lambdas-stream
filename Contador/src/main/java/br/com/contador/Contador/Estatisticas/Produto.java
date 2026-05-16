package br.com.contador.Contador.Estatisticas;

//Dada a lista de produtos acima, agrupe-os por categoria em um Map<String, List<Produto>>.
//Dada a lista de produtos acima, conte quantos produtos há em cada categoria e
// armazene em um Map<String, Long>.
//Dada a lista de produtos acima, encontre o produto mais caro de cada categoria e
// armazene o resultado em um Map<String, Optional<Produto>>.

public class Produto {
    private String nome;
    private double preco;
    private String categoria;

    public Produto(String nome, double preco, String categoria) {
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
