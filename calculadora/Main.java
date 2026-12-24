import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("-- Calculadora --");
            System.out.print("Digite o primeiro valor: ");
            double num1 = scanner.nextDouble();
            System.out.print("Digite o segundo valor: ");
            double num2 = scanner.nextDouble();
            System.out.print("Operação (somar, diminuir, multiplicar, dividir): ");
            String opcao = scanner.next().trim().toLowerCase();

            switch (opcao) {
                case "somar" -> System.out.printf("A soma de %.2f + %.2f é %.2f%n", num1, num2, num1 + num2);
                case "diminuir" -> System.out.printf("A subtração de %.2f - %.2f é %.2f%n", num1, num2, num1 - num2);
                case "multiplicar" -> System.out.printf("A multiplicação de %.2f * %.2f é %.2f%n", num1, num2, num1 * num2);
                case "dividir" -> {
                    if (num2 == 0) {
                        System.out.println("Erro: divisão por zero não é permitida.");
                    } else {
                        System.out.printf("A divisão de %.2f / %.2f é %.2f%n", num1, num2, num1 / num2);
                    }
                }
                default -> System.out.println("Operação inválida.");
            }
        }
    }
}
