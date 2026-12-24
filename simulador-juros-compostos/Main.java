import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Valor inicial do investimento: R$ ");
        double saldo = scanner.nextDouble();

        System.out.print("Por quantos meses quer deixar rendendo? ");
        int totalMeses = scanner.nextInt();

        System.out.println("\n--- EVOLUÇÃO DO SALDO (1% ao mês) ---");


        for (int mes = 1; mes <= totalMeses; mes++) {
            saldo = saldo + (saldo * 0.01);
            System.out.printf("Mês %d -> Saldo: R$ %.2f\n", mes, saldo);
        }

        System.out.printf("\nValor final acumulado: R$ %.2f\n", saldo);
        scanner.close();
    }
}
