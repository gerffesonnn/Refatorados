package Execicio1_Sistema_de_Controle_de_biblioteca_escolar_refactor;

import java.util.Scanner;

public class ex_001 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product p = new Product();

        System.out.println("=== CADASTRO DO PRODUTO ===");

        System.out.print("Nome do produto: ");
        p.nome = sc.nextLine();

        System.out.print("Preço do produto: ");
        p.preco = sc.nextDouble();

        System.out.println();

        p.exibirProduto();

        sc.nextLine();

        Biblioteca biblioteca = new Biblioteca();

        System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");

        System.out.print("A matrícula existe? (true/false): ");
        boolean matricula = sc.nextBoolean();

        if (!matricula) {

            Biblioteca b1 = new Biblioteca(matricula);

            b1.realizarEmprestimo();

        } else {

            System.out.print("Possui multa? (true/false): ");
            boolean multa = sc.nextBoolean();

            if (multa) {

                Biblioteca b2 = new Biblioteca(matricula, multa);

                b2.realizarEmprestimo();

            } else {

                System.out.print("Quantidade de livros emprestados: ");
                int livros = sc.nextInt();

                if (livros >= 3) {

                    Biblioteca b3 = new Biblioteca(matricula, multa, livros);

                    b3.realizarEmprestimo();

                } else {

                    sc.nextLine();

                    System.out.print("Digite o código do livro: ");
                    String codigo = sc.nextLine();

                    System.out.print("Livro disponível? (true/false): ");
                    boolean disponivel = sc.nextBoolean();

                    Biblioteca bibliotecaFinal = new Biblioteca(
                            matricula,
                            multa,
                            livros,
                            disponivel,
                            codigo
                    );

                    bibliotecaFinal.realizarEmprestimo();
                }
            }
        }

        sc.nextLine();

        CompraOnline compra = new CompraOnline();

        System.out.println("\n=== SISTEMA DE COMPRA ONLINE ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Endereço: ");
        String endereco = sc.nextLine();

        System.out.print("Forma de pagamento: ");
        String formaPagamento = sc.nextLine();

        System.out.print("Valor da compra: ");
        double valorCompra = sc.nextDouble();

        CompraOnline compraFinal = new CompraOnline(
                nome,
                cpf,
                endereco,
                formaPagamento,
                valorCompra
        );

        compraFinal.calcularFrete();

        System.out.println("Total da compra: R$" + compraFinal.total);

        System.out.print("Cartão aprovado? (true/false): ");
        compraFinal.cartaoAprovado = sc.nextBoolean();

        compraFinal.finalizarCompra();

        sc.close();
    }
}

class Product {

    String nome;
    double preco;

    Product() {

        nome = "Sem nome";
        preco = 0.0;
    }

    Product(String nome, double preco) {

        this.nome = nome;
        this.preco = preco;
    }

    void exibirProduto() {

        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
}

