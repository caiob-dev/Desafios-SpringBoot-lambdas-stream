package br.com.contador.Contador.Classes;

import br.com.contador.Contador.Interfaces.Multiplicacao;
import br.com.contador.Contador.Interfaces.NumeroPrimo;
import br.com.contador.Contador.Interfaces.Palindromo;
import br.com.contador.Contador.Interfaces.TransformarEmMaiusculas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Lambda  {
    public static void main(String[] args) {
//       Multiplicacao multiplicacao = (a,b) -> a*b;
//        System.out.println(multiplicacao.multiplicacao(1,2));

//        NumeroPrimo primo = n -> {
//            if(n<= 1) return false;
//
//            for (int i = 2; i < Math.sqrt(n); i++) {
//                if(n % i == 0) return false;
//            }
//            return true;
//        };
//
//        System.out.println(primo.verificaPrimo(1));
//        System.out.println(primo.verificaPrimo(17));

//        TransformarEmMaiusculas tm = s -> s.toUpperCase();
//
//        System.out.println(tm.transformarStrings("olá"));

        //Palindromo palindromo = p -> p.equals(new StringBuilder(p).reverse().toString());

//        Palindromo palindromo = p -> p.equals(new StringBuilder(p).reverse().toString());
//        System.out.println(palindromo.verificarPalindromo("ol"));
//        System.out.println(palindromo.verificarPalindromo("arara"));

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        numeros.replaceAll(n-> n * 3);

        System.out.println(numeros);

        // Crie uma expressão lambda que ordene uma lista de strings em ordem alfabética.
        // Dica: a função sort, das Collections, recebe uma interface funcional como parâmetro, assim como vimos na função forEach.

        List<String> palavras = Arrays.asList("alo", "eai", "bro");
        palavras.sort(String::compareTo);
        //palavras.sort((a,b) -> a.compareTo(b));
        System.out.println(palavras);

        //- Crie uma função lambda que recebe dois números e divide o primeiro pelo segundo.
        // A função deve lançar uma exceção de tipo ArithmeticException se o divisor for zero.

        Lambda l = new Lambda();
        l.lambdaDividir(5,5);
        l.lambdaDividir(100,5);
    }
    public void lambdaDividir(double a, double b) {
        if( a == 0 && b == 0) {
            throw new ArithmeticException("Números divididos por 0 são 0");
        }

        double divisao = a / b;
        int resultado = (int) divisao;

        System.out.println(resultado);
    }


}
