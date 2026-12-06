import java.util.Scanner;

public class SimuladorDeCaixa {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int produtosDistintos = 0;
        int produtosTotais = 0;
        double subtotal = 0;

        System.out.println("\n=== CAIXA SUPERMERCADO ===\n");
        System.out.print("> Insira o nome do produto (ou 'SAIR' para encerrar): ");
        String nomeProduto = scanner.nextLine().trim().toUpperCase();

        while (!nomeProduto.equalsIgnoreCase("SAIR")) {
            System.out.print("> Preço unitário: R$ ");
            double precoProduto = scanner.nextDouble();

            System.out.print("> Quantidade: ");
            int quantidadeProduto = scanner.nextInt();
            scanner.nextLine();

            if (precoProduto > 0 && quantidadeProduto > 0) {
                double subtotalProduto = precoProduto * quantidadeProduto;
                System.out.printf("-> Adicionado: %s | -> Subtotal: R$ %.2f\n\n", nomeProduto, subtotalProduto);
                produtosDistintos ++;
                produtosTotais += quantidadeProduto;
                subtotal += subtotalProduto;
            } else {
                System.out.println("[ERRO] Preço ou quantidade inválidos. O item inserido foi ignorado!");
            }

            System.out.print("> Insira o nome do produto (ou 'SAIR' para encerrar): ");
            nomeProduto = scanner.nextLine().trim().toUpperCase();
        }

        double total;
        double desconto = 0;

        System.out.print("> Possui cupom de desconto? (Digite o cupom se houver ou 'nao' se não houver): ");
        String cupomDesconto = scanner.nextLine().trim();
        while (!cupomDesconto.equalsIgnoreCase("java10") && !cupomDesconto.equalsIgnoreCase("nao")) {
            System.out.print("O cupom inserido é inválido. Insira um cupom válido ou utilize 'nao' caso não houver um.\n" +
                    "> Possui cupom de desconto? (Digite o cupom se houver ou 'nao' se não houver): ");
            cupomDesconto = scanner.nextLine().trim();
        }

        if (cupomDesconto.equalsIgnoreCase("java10")) {
            desconto = subtotal * 0.1;
            total = subtotal - desconto;
        } else {
            total = subtotal;
        }

        System.out.println("==============================\n       RESUMO DA COMPRA       \n==============================");
        System.out.printf("%-20s%10d%n", "Produtos distintos:", produtosDistintos);
        System.out.printf("%-20s%10d%n", "Total de unidades:", produtosTotais);
        System.out.printf("%-20s R$ %6.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-20s R$ %6.2f%n", "Desconto (10%):", desconto);
        System.out.printf("%-20s R$ %6.2f%n", "Total a pagar:", total);
        System.out.println("==============================");

        scanner.close();
    }
}
