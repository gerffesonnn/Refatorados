package Sistema_de_Compra_Online_refactor;

class Product {

    String nome;
    double preco;

    // Construtor customizado obrigando a passagem de parâmetros (Conforme pág. 4)
    Product(String nome, double preco) {
        this.nome = nome;   // 'this' diferencia o atributo da variável local (Conforme pág. 5 e 6)
        this.preco = preco;
    }

    void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
}

class CompraOnline {

    String nome;
    String cpf;
    String endereco;
    String formaPagamento;

    double valorCompra;
    double frete;
    double total;

    boolean cartaoAprovado;

    // Construtor customizado obrigando a instanciação com dados populados (Conforme pág. 4)
    CompraOnline(String nome,
                 String cpf,
                 String endereco,
                 String formaPagamento,
                 double valorCompra) {

        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.formaPagamento = formaPagamento;
        this.valorCompra = valorCompra;
    }

    void calcularFrete() {
        if (valorCompra > 500) {
            frete = 0;
            System.out.println("Frete grátis!");
        } else {
            frete = 25;
            System.out.println("Frete de R$25 adicionado.");
        }
        total = valorCompra + frete;
    }

    void finalizarCompra() {
        if (!cartaoAprovado) {
            System.out.println("Pagamento não autorizado.");
            System.out.println("Pedido encerrado.");
        } else {
            int numeroPedido = (int)(Math.random() * 10000);
            System.out.println("Número do pedido: " + numeroPedido);
            System.out.println("Compra registrada.");
            System.out.println("Confirmação enviada.");
            System.out.println("Compra realizada com sucesso.");
        }
    }
}