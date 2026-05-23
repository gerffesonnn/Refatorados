package Sistema_de_Compra_Online_refactor;

import java.util.Scanner;

public class EX_002 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== CADASTRO DO PRODUTO ===");

        String nomeProduto = "";
        System.out.print("Nome do produto: ");
        do {
            nomeProduto = sc.nextLine();
        } while (nomeProduto.trim().isEmpty());

        System.out.print("Preço do produto: ");
        double precoProduto = sc.nextDouble();

        // Instanciação usando as regras de construtor (até pág 6)
        Product p = new Product(nomeProduto, precoProduto);

        System.out.println();
        p.exibirProduto();

        sc.nextLine(); // Limpeza do buffer do Scanner

        System.out.println("\n=== SISTEMA DE COMPRA ONLINE ===");

        String nome = "";
        System.out.print("Nome: ");
        do {
            nome = sc.nextLine();
        } while (nome.trim().isEmpty());

        String cpf = "";
        System.out.print("CPF: ");
        do {
            cpf = sc.nextLine();
        } while (cpf.trim().isEmpty());

        String endereco = "";
        System.out.print("Endereço: ");
        do {
            endereco = sc.nextLine();
        } while (endereco.trim().isEmpty());

        String formaPagamento = "";
        System.out.print("Débito ou Crédito: ");
        do {
            formaPagamento = sc.nextLine();
        } while (formaPagamento.trim().isEmpty());

        System.out.print("Valor da compra: ");
        double valorCompra = sc.nextDouble();

        // Instanciação obrigatória por construtor customizado
        CompraOnline compraFinal = new CompraOnline(
                nome,
                cpf,
                endereco,
                formaPagamento,
                valorCompra
        );

        System.out.print("Cartão aprovado? (true/false): ");
        compraFinal.cartaoAprovado = sc.nextBoolean();

        System.out.println("\n=== RESUMO DA COMPRA ===");
        System.out.println("Cliente: " + compraFinal.nome);
        System.out.println("Forma de Pagamento: " + compraFinal.formaPagamento);
        System.out.println("Valor Inicial: R$ " + compraFinal.valorCompra);

        // Executa o cálculo e exibe a mensagem do frete
        compraFinal.calcularFrete();

        // Exibe o valor final com o frete incluído
        System.out.println("Valor total a pagar: R$ " + compraFinal.total);
        System.out.println("------------------------");

        compraFinal.finalizarCompra();

        sc.close();
    }
}