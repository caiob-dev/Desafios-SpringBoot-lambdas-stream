package br.com.contador.Contador.Classes;

public class Assinaturas {
    private String nome;

    public Assinaturas(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Assinaturas{" +
                "nome='" + nome + '\'' +
                '}';
    }
}
