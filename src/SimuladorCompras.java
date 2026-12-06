void main() {
    Scanner scanner = new Scanner(System.in);

    int quantidadeProdutos = 0;
    double valorTotal = 0;
    String resposta = "S";

    while (resposta.equalsIgnoreCase("S")) {
        IO.print("> Preço do produto: R$ ");
        double precoProduto = scanner.nextDouble();
        scanner.nextLine();

        quantidadeProdutos++;
        valorTotal += precoProduto;

        IO.print("> Deseja adicionar outro produto? (S/N): ");
        resposta = scanner.nextLine();

        while (!resposta.equalsIgnoreCase("N") && !resposta.equalsIgnoreCase("S")) {
            IO.print("Resposta inválida, tente novamente. Responda somente com 'S' ou 'N'.\n" +
                    "> Deseja adicionar outro produto? (S/N): ");
            resposta = scanner.nextLine();
        }
    }

    double precoMedio = valorTotal / quantidadeProdutos;

    IO.println("===== RESUMO DA COMPRA =====");
    System.out.printf("""
            Quantidade de produtos: %d
            Valor total: R$ %.2f
            Preço médio: R$ %.2f""", quantidadeProdutos, valorTotal, precoMedio);

    scanner.close();
}
