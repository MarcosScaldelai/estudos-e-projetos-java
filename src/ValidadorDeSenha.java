void main() {
    Scanner scanner = new Scanner(System.in);

    String senha;
    int caracteres;
    boolean apenasNumeros;
    boolean requisitos = false;

    while (!requisitos) {
        IO.print("> Digite a sua senha: ");
        senha = scanner.nextLine();

        apenasNumeros = senha.matches("[0-9]+");
        caracteres = senha.length();

        if (caracteres != 6) {
            IO.println("Senha inválida! Sua senha deve possuir exatamente 6 caracteres numéricos.");
        } else if (!apenasNumeros) {
            IO.println("Senha inválida! Utilize somente números.");
        } else {
            requisitos = true;
            IO.println("Senha cadastrada com sucesso!");
        }
    }

    scanner.close();
}
