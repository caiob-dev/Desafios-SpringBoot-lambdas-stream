package br.com.contador.Contador.Estatisticas;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        //Dada a lista de números inteiros a seguir, encontre o maior número dela.
        List<Integer> numeros = Arrays.asList(10, 20, 30, 40, 50);

        Optional<Integer> maiorNumero = numeros.stream()
                .max(Integer::compare);
        maiorNumero.ifPresent(System.out::println);

        //Dada a lista de palavras (strings) abaixo, agrupe-as pelo seu tamanho. No código a seguir, há um exemplo prático do resultado esperado.

        List<String> palavras = Arrays.asList("java", "stream", "lambda", "code");
        Map<Integer, List<String>> map = palavras.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(map);
        // Resultado Esperado: {4=[java, code], 6=[stream, lambda]}

        // Dada a lista de nomes abaixo, concatene-os separados por vírgula. No código a seguir, há um exemplo prático do resultado esperado.

        List<String> nomes = Arrays.asList("Alice", "Bob", "Charlie");
        String resultado = nomes.stream()
                .collect(Collectors.joining(", "));

        System.out.println(resultado);
        // Resultado Esperado: "Alice, Bob, Charlie"

        //Dada a lista de números inteiros abaixo, calcule a soma dos quadrados dos números pares.
        //
        List<Integer> numerosPares = Arrays.asList(1, 2, 3, 4, 5, 6);
        int calcularPares = numerosPares.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .reduce(0, Integer::sum);

        System.out.println(calcularPares);

        //Dada uma lista de números inteiros, separe os números pares dos ímpares.
        List<Integer> numeross = Arrays.asList(1, 2, 3, 4, 5, 6);

        Map<Boolean, List<Integer>> dividindo = numeross.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 ==0));

        System.out.println("Números pares: " + dividindo.get(true));
        System.out.println("Números pares: " + dividindo.get(false));

        List<Produto> produtos = Arrays.asList(
                new Produto("Smartphone", 800.0, "Eletrônicos"),
                new Produto("Notebook", 1500.0, "Eletrônicos"),
                new Produto("Teclado", 200.0, "Eletrônicos"),
                new Produto("Cadeira", 300.0, "Móveis"),
                new Produto("Monitor", 900.0, "Eletrônicos"),
                new Produto("Mesa", 700.0, "Móveis")
        );

        Map<String, List<Produto>> lista = produtos.stream()
                        .collect(Collectors.groupingBy(Produto::getCategoria));

        System.out.println(lista);

        Map<String, Long> qtd = produtos.stream()
                .collect(Collectors.groupingBy(Produto::getCategoria, Collectors.counting()));

        System.out.println(qtd);

        Map<String, Optional<Produto>> produtoMaisCaroPorCategoria = produtos.stream()
                .collect(Collectors.groupingBy(Produto::getCategoria,
                        Collectors.maxBy(Comparator.comparingDouble(Produto::getPreco))));
        System.out.println(produtoMaisCaroPorCategoria);

        //Dada a lista de produtos acima, calcule o total dos preços dos produtos em cada
        // categoria e armazene o resultado em um Map<String, Double>.

        Map<String, Double> totalPrecoCategoria = produtos.stream()
                .collect(Collectors.groupingBy(Produto::getCategoria,
                        Collectors.summingDouble(Produto::getPreco)));

        System.out.println(totalPrecoCategoria);
    }
}
