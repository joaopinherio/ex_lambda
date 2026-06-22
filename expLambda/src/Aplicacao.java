import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import Produto.Tipo;

public class Aplicacao {

    // Colecao de produtos
    private ArrayList<Produto> estoque;

    // Inicializacao da colecao
    public Aplicacao() {
        estoque = new ArrayList<>();
        estoque.add(new Produto(111,"Abacate",11.11,1.11, Produto.Tipo.PERECIVEL));
        estoque.add(new Produto(222,"Computador",22222.22,22.22, Produto.Tipo.NAO_PERECIVEL));
        estoque.add(new Produto(333,"Carne",33.33,3.33, Produto.Tipo.PERECIVEL));
        estoque.add(new Produto(444,"TV",4444.44,44.44, Produto.Tipo.NAO_PERECIVEL));
        estoque.add(new Produto(555,"Web Cam",555.55,5.55, Produto.Tipo.NAO_PERECIVEL));
        estoque.add(new Produto(666,"Tomate",66.66,66.66, Produto.Tipo.PERECIVEL));
        estoque.add(new Produto(777,"Tablet",777.77,77.77, Produto.Tipo.NAO_PERECIVEL));
    }

    public void executa() {
        // Desafio 1: Mostrar todos os dados dos produtos do estoque
        System.out.println("\n====================");
        System.out.println("1: Mostrar todos os dados dos produtos do estoque");
        mostrarTdsProdutos();

        // Desafio 2: Mostrar todos codigos dos produtos do estoque
        System.out.println("\n====================");
        System.out.println("2: Mostrar todos codigos dos produtos do estoque");
        mostrarTdsCodigosP();

        // Desafio 3: Mostrar todos nomes dos produtos do estoque
        System.out.println("\n====================");
        System.out.println("3: Mostrar todos nomes dos produtos do estoque");
        mostraTdsNomesP();

        // Desafio 4: Mostrar todos precos dos produtos do estoque
        System.out.println("\n====================");
        System.out.println("4: Mostrar todos precos dos produtos do estoque");
        mostraTdsPrecosP();

        // Desafio 5: Mostrar o somatorio de preco de todos os produtos do estoque
        System.out.println("\n====================");
        System.out.println("5: Mostrar o somatorio de preco de todos os produtos do estoque");
        mostraSomatorioPrecos();
        
        // Desafio 6: Mostrar o somatorio de impostos de todos os produtos do estoque
        System.out.println("\n====================");
        System.out.println("6: Mostrar o somatorio de impostos de todos os produtos do estoque");
        mostraSomatorioImpostos();

        // Desafio 7: Mostrar a quantidade de produtos do estoque
        System.out.println("\n====================");
        System.out.println("7: Mostrar a quantidade de produtos do estoque");
        mostraQuantidadeProdutos();

        // Desafio 8: Mostrar a quantidade de produtos do estoque com imposto acima de 10.00
        System.out.println("\n====================");
        System.out.println("8: Mostrar a quantidade de produtos do estoque com imposto acima de 10.00");
        mostraQuantidadeProdutosByImposto();

        // Desafio 9: Mostrar a quantidade de produtos do estoque do tipo PERECIVEL
        System.out.println("\n====================");
        System.out.println("9: Mostrar a quantidade de produtos do estoque do tipo PERECIVEL");
        mostraQuantidadeProdutosPerecivel();

        // Desafio 10: Mostrar os produtos do estoque com preco acima de 1000.00
        System.out.println("\n====================");
        System.out.println("10: Mostrar os dados os produtos do estoque com preco acima de 1000.00");
        mostraProdutosbyPrecoAcima();

        // Desafio 11: Mostrar os nomes dos produtos do estoque com preco abaixo de 100.00
        System.out.println("\n====================");
        System.out.println("11: Mostrar os nomes dos produtos do estoque com preco abaixo de 100.00");
        mostraNomeProdutosPrecoAbaixo();

        // Desafio 12: Mostrar a media de precos dos produtos do estoque com preco entre 100.00 e 1000.00
        System.out.println("\n====================");
        System.out.println("12: Mostrar a media de precos dos produtos do estoque com preco entre 100.00 e 1000.00");
        mostraMediaProdutosEntreValor();

        // Desafio 13: Mostrar os codigos e nomes dos produtos com imposto acima de 40.00
        System.out.println("\n====================");
        System.out.println("13: Mostrar os codigos, nomes e impostos dos produtos com imposto acima de 40.00");
        mostraCodigoNomeByImposto();

        // Desafio 14: criar uma lista com os produtos de preco acima de 1000.00
        // Depois mostra os produtos desta nova lista
        System.out.println("\n====================");
        System.out.println("14: Criar uma lista com os codigos e nomes dos produtos de preco acima de 1000.00");
        System.out.println("Depois mostra dados desta nova lista");
        criaListaByPreco();

        // Desafio 15: Criar uma lista com os nomes e impostos dos produtos de imposto menor que 10.00
        // Depois mostra os produtos desta nova lista
        System.out.println("\n====================");
        System.out.println("15: Criar uma lista com os codigos e nomes dos produtos de imposto menor que 10.00");
        System.out.println("Depois mostra dados desta nova lista");
        criaListByImposto();


        // Desafio 16: Criar um dicionario com listas (para PERECIVEL e NAO_PERECIVEL)
        // Depois mostra os produtos do dicionario por tipo
        System.out.println("\n====================");
        System.out.println("16: Criar um dicionario com listas (para PERECIVEL e NAO_PERECIVEL)");
        System.out.println("Depois mostra os produtos do dicionario por tipo");

    }

    // Desafio 1: Mostrar todos os dados dos produtos do estoque
    public void mostrarTdsProdutos(){
        estoque.forEach(n -> System.out.println(n.toString()));
    }

    // Desafio 2: Mostrar todos codigos dos produtos do estoque
    public void mostrarTdsCodigosP(){
        estoque.forEach(n -> System.out.println(n.getCodigo()));
    }

    // Desafio 3: Mostrar todos nomes dos produtos do estoque
    public void mostraTdsNomesP(){
        estoque.forEach(n -> System.out.println(n.getNome()));
    }

    // Desafio 4: Mostrar todos precos dos produtos do estoque
    public void mostraTdsPrecosP(){
        estoque.forEach(n -> System.out.println(n.getPreco()));
    }

    // Desafio 5: Mostrar o somatorio de preco de todos os produtos do estoque
    public void mostraSomatorioPrecos(){
        double resultado = estoque.stream()
        .mapToDouble(Produto :: getPreco)
        .sum();

        System.out.println(resultado);
    }

    //desafio 6
    public void mostraSomatorioImpostos(){
        double result = estoque.stream()
        .mapToDouble(Produto :: getImposto)
        .sum();

        System.out.println(result);
    }
     // Desafio 7: Mostrar a quantidade de produtos do estoque
    public void mostraQuantidadeProdutos(){
        long count = estoque.stream()
        .count();

        System.out.println(count);
    }
    
    // Desafio 8: Mostrar a quantidade de produtos do estoque com imposto acima de 10.00
    public void mostraQuantidadeProdutosByImposto(){
        long count = estoque.stream()
        .filter(p -> p.getImposto() > 10)
        .count();

        System.out.println(count);
    }
    
    // Desafio 9: Mostrar a quantidade de produtos do estoque do tipo PERECIVEL
    public void mostraQuantidadeProdutosPerecivel(){
        long count = estoque.stream()
        .filter(p -> p.getTipo().toString().equals("PERECIVEL"))
        .count();

        System.out.println(count);
    }

    // Desafio 10: Mostrar os produtos do estoque com preco acima de 1000.00
    public void mostraProdutosbyPrecoAcima(){
        estoque.stream()
        .filter(p -> p.getPreco() > 1000)
        .forEach(p -> System.out.println(p));
    }

    // Desafio 11: Mostrar os nomes dos produtos do estoque com preco abaixo de 100.00
    public void mostraNomeProdutosPrecoAbaixo(){
        estoque.stream()
        .filter(p -> p.getPreco() > 100)
        .forEach(p -> System.out.println(p.getNome()));
    }
    // Desafio 12: Mostrar a media de precos dos produtos do estoque com preco entre 100.00 e 1000.00
    public void mostraMediaProdutosEntreValor(){
        double sum = estoque.stream()
        .filter(p -> p.getPreco() >= 100 && p.getPreco() <= 1000)
        .mapToDouble(Produto :: getPreco)
        .sum();

        long count = estoque.stream()
        .filter(p -> p.getPreco() >= 100 && p.getPreco() <= 1000)
        .count();
        System.out.println(sum / count);
    }

    // Desafio 13: Mostrar os codigos e nomes dos produtos com imposto acima de 40.00
    public void mostraCodigoNomeByImposto(){
        estoque.stream()
        .filter(p -> p.getImposto() > 40)
        .forEach(p -> System.out.println(p.getCodigo() + " ; " + p.getNome()));
    }

    // Desafio 14: criar uma lista com os produtos de preco acima de 1000.00
    // Depois mostra os produtos desta nova lista
    public void criaListaByPreco(){
        List<Produto> listaProdutos = estoque.stream()
        .filter(p -> p.getPreco() > 1000)
        .collect(Collectors.toList());

        listaProdutos.forEach(p -> System.out.println(p.toString()));
    }

    // Desafio 15: Criar uma lista com os nomes e impostos dos produtos de imposto menor que 10.00
    // Depois mostra os produtos desta nova lista
    public void criaListByImposto(){
        List<String> listaNomeImposto = estoque.stream()
        .filter(p -> p.getImposto() < 10)
        .map(p -> p.getNome() + "; " +p.getImposto())
        .collect(Collectors.toList());

        listaNomeImposto.forEach(p -> System.out.println(p));
    }
}
