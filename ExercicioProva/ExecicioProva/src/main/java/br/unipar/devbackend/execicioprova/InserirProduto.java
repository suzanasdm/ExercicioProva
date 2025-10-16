package br.unipar.devbackend.execicioprova;

import br.unipar.devbackend.execicioprova.Model.Produto;
import br.unipar.devbackend.execicioprova.Repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;

import java.math.BigDecimal;
import java.util.Scanner;

public class InserirProduto  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();


        System.out.print("Digite o preço do produto: ");
        BigDecimal preco = scanner.nextBigDecimal();


        Produto produto = new Produto(nome, preco);


        System.out.println("\nProduto cadastrado com sucesso!");
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Preço: R$" + produto.getPreco());

        scanner.close();
    }
}
