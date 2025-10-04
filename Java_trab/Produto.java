import java.util.Scanner;

public class Produto {

    private int codigo;
    private String nome;
    private double preco;
    private int quantidadeEstoque;
    private int estoqueMinimo;

    public Produto(int codigo, String nome, double preco, int quantidadeEstoque, int estoqueMinimo) {
        this.codigo = codigo;
        this.nome = nome;
        setPreco(preco);
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
    }

    public void vender(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para venda.");
            return;
        }

        if (quantidade > this.quantidadeEstoque) {
            System.out.println("Não há estoque suficiente para a venda.");
        } else {
            this.quantidadeEstoque -= quantidade;
            System.out.println("Venda realizada: " + quantidade + " unidades de " + this.nome + ".");
        }

        if (verificarEstoqueBaixo()) {
            System.out.println("Alerta: Estoque de " + this.nome + " está abaixo do mínimo!");
        }
    }

    public void repor(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para reposição.");
            return;
        }
        this.quantidadeEstoque += quantidade;
        System.out.println("Reposição realizada: " + quantidade + " unidades de " + this.nome + ".");
    }

    public void aplicarDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Percentual de desconto inválido. Deve estar entre 0 e 100.");
            return;
        }
        double desconto = (this.preco * percentual) / 100;
        this.preco -= desconto;
        System.out.println("Desconto de " + percentual + "% aplicado. Novo preço: R$" + String.format("%.2f", this.preco));
    }

    private boolean verificarEstoqueBaixo() {
        return this.quantidadeEstoque < this.estoqueMinimo;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getQuantidadeEstoque() {
        return this.quantidadeEstoque;
    }

    public String getNome() {
        return this.nome;
    }

    private void setPreco(double preco) {
        if (preco < 0) {
            this.preco = 0;
        } else {
            this.preco = preco;
        }
    }

    public static void exibirMenu() {
        System.out.println("\n=== Menu de Gerenciamento de Produto ===");
        System.out.println("1. Vender Produto");
        System.out.println("2. Repor Estoque");
        System.out.println("3. Aplicar Desconto");
        System.out.println("4. Exibir Informações do Produto");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Produto produto = new Produto(1, "Camiseta", 50.0, 100, 20);

        int opcao;
        do {
            exibirMenu();
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a quantidade a ser vendida: ");
                    int quantidadeVenda = scanner.nextInt();
                    produto.vender(quantidadeVenda);
                    break;

                case 2:
                    System.out.print("Digite a quantidade a ser reposta: ");
                    int quantidadeRepor = scanner.nextInt();
                    produto.repor(quantidadeRepor);
                    break;

                case 3:
                    System.out.print("Digite o percentual de desconto: ");
                    double percentualDesconto = scanner.nextDouble();
                    produto.aplicarDesconto(percentualDesconto);
                    break;

                case 4:
                    System.out.println("\nInformações do Produto:");
                    System.out.println("Nome: " + produto.getNome());
                    System.out.println("Preço: R$" + String.format("%.2f", produto.getPreco()));
                    System.out.println("Estoque: " + produto.getQuantidadeEstoque());
                    System.out.println("Estoque Mínimo: " + produto.estoqueMinimo);
                    break;

                case 5:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 5);

        scanner.close();
    }
}
