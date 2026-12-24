import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int saldo = 1000;
            System.out.println("-- Caixa eletrônico --");
            System.out.println("Você tem R$ " + saldo + " de saldo.");
            System.out.println("1. Sacar\n2. Depositar\n3. Sair");
            System.out.print("Digite sacar, depositar ou sair: ");
            String resposta = scanner.next();

            if (resposta.equalsIgnoreCase("sacar")) {
                System.out.print("Quanto você quer sacar? ");
                int quantidade = scanner.nextInt();
                if (quantidade <= 0) {
                    System.out.println("Informe um valor positivo.");
                } else if (quantidade > saldo) {
                    System.out.println("Saldo insuficiente!");
                } else {
                    saldo -= quantidade;
                    System.out.println("Você sacou R$ " + quantidade + ". Saldo: R$ " + saldo);
                }
            } else if (resposta.equalsIgnoreCase("depositar")) {
                System.out.print("Quanto você quer depositar? ");
                int quantidade = scanner.nextInt();
                if (quantidade <= 0) {
                    System.out.println("Informe um valor positivo.");
                } else {
                    saldo += quantidade;
                    System.out.println("Você depositou R$ " + quantidade + ". Saldo: R$ " + saldo);
                }
            } else if (resposta.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando atendimento...");
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }
}
