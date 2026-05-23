package Sistema_de_Agendamento_Médico_refactor;

import java.util.Scanner;

public class ex_003 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product p = new Product();

        System.out.println("=== CADASTRO DO PRODUTO ===");

        String nomeProduto = "";

        while (nomeProduto.isEmpty()) {

            System.out.print("Nome do produto: ");
            nomeProduto = sc.nextLine();
        }

        double precoProduto = 0;

        while (precoProduto <= 0) {

            System.out.print("Preço do produto: ");
            precoProduto = sc.nextDouble();
        }

        p.setNome(nomeProduto);
        p.setPreco(precoProduto);

        System.out.println();

        p.exibirProduto();

        sc.nextLine();

        System.out.println("\n=== AGENDAMENTO DE CONSULTA ===");

        String cpf = "";

        while (cpf.isEmpty()) {

            System.out.print("CPF: ");
            cpf = sc.nextLine();
        }

        String nome = "";

        while (nome.isEmpty()) {

            System.out.print("Nome: ");
            nome = sc.nextLine();
        }

        String especialidade = "";

        while (especialidade.isEmpty()) {

            System.out.print("Especialidade desejada: ");
            especialidade = sc.nextLine();
        }

        System.out.print("Paciente cadastrado? (true/false): ");
        boolean cadastrado = sc.nextBoolean();

        Paciente paciente = new Paciente(
                cpf,
                nome,
                especialidade,
                cadastrado
        );

        Agendamento agendamento = new Agendamento();

        agendamento.agendarConsulta(paciente);

        sc.close();
    }
}

class Product {

    private String nome;
    private double preco;

    Product() {

        nome = "Sem nome";
        preco = 0.0;
    }

    Product(String nome, double preco) {

        this.nome = nome;
        this.preco = preco;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }

    public void setPreco(double preco) {

        this.preco = preco;
    }

    public String getNome() {

        return nome;
    }

    public double getPreco() {

        return preco;
    }

    void exibirProduto() {

        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
}