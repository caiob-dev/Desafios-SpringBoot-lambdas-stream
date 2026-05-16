package br.com.contador.Contador.Streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);
//        numeros.stream()
//                .filter(numero -> numero % 2 == 0)
//                .forEach(System.out::println);

//        List<String> palavras = Arrays.asList("java", "stream", "lambda");
//        palavras.stream()
//                .map(p -> p.toUpperCase())
//                .forEach(System.out::println);

        //Dada a lista de números inteiros abaixo, filtre os números ímpares, multiplique cada um por 2 e colete os resultados em uma nova lista.
//        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);
//        numeros.stream()
//                .filter(n -> n % 2 == 1)
//                .map(n -> n * 2)
//                .forEach(System.out::println);

        //Dada a lista de strings abaixo, remova as duplicatas (palavras que aparecem mais de uma vez) e imprima o resultado.
//        List<String> palavras = Arrays.asList("apple", "banana", "apple", "orange", "banana");
//
//        palavras.stream()
//                .distinct()
//                .forEach(System.out::println);

        //Dada a lista de sublistas de números inteiros abaixo, extraia todos os números primos em uma única lista e os ordene em ordem crescente.
        List<List<Integer>> listaDeNumeros = Arrays.asList(
                Arrays.asList(1, 2, 3, 4),
                Arrays.asList(5, 6, 7, 8),
                Arrays.asList(9, 10, 11, 12)
        );

        List<Integer> numerosPrimos = listaDeNumeros.stream()
                .flatMap(List::stream)
                .filter(Main::ehPrimo)
                .sorted()
                .toList();

        System.out.println("Números primos: " + numerosPrimos);

//        List<Pessoa> pessoas = Arrays.asList(
//                new Pessoa("Alice", 22),
//                new Pessoa("Bob", 17),
//                new Pessoa("Charlie", 19)
//        );
//
//        pessoas.stream()
//                .filter(p -> p.getIdade() > 18)
//                .map(Pessoa::getNome)
//                .sorted()
//                .forEach(System.out::println);


        List<Produtos> produtos = Arrays.asList(
                new Produtos("Smartphone", 800.0, "Eletrônicos"),
                new Produtos("Notebook", 1500.0, "Eletrônicos"),
                new Produtos("Teclado", 200.0, "Eletrônicos"),
                new Produtos("Mouse", 300.0, "Eletrônicos"),
                new Produtos("Cadeira", 300.0, "Móveis"),
                new Produtos("Monitor", 900.0, "Eletrônicos"),
                new Produtos("Mesa", 700.0, "Móveis")
        );

        List<Produtos> produtosFiltrados = produtos.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase("Eletrônicos"))
                .filter(p -> p.getPreco() < 1000)
                .sorted((p1, p2) -> Double.compare(p1.getPreco(), p2.getPreco()))
                //.toList();
                .toList().subList(0, 3);

        System.out.println("Produtos: " + produtosFiltrados);
    }

    public static boolean ehPrimo(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i < Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
