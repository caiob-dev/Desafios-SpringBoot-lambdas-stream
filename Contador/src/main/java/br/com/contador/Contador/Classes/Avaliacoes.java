package br.com.contador.Contador.Classes;

import java.util.List;

public class Avaliacoes <T>{
    private T item;
    private double nota;
    private String comentario;

    public Avaliacoes(T item, double nota, String comentario) {

        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve ser entre 0 e 10");
        }

        this.item = item;
        this.nota = nota;
        this.comentario = comentario;
    }

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public static <T> double calcularMediaAvaliacoes(List<Avaliacoes<T>> avaliacoes){
        if (avaliacoes.isEmpty()) {
            throw new IllegalArgumentException("A lista de avaliacoes deve ser preenchida");
        }
        double soma = 0;

        for(Avaliacoes<T> avaliacao : avaliacoes) {
            soma+= avaliacao.getNota();
        }
        return soma / avaliacoes.size();
    }

    @Override
    public String toString() {
        return "Avaliacoes{" +
                "item=" + item +
                ", nota=" + nota +
                ", comentario='" + comentario + '\'' +
                '}';
    }
}
