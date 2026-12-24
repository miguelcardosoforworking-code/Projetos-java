import java.util.Scanner;

public class Main {
    // Cotações fixas e ilustrativas, em reais por unidade da moeda.
    private static final double REAL_POR_DOLAR = 5.65;
    private static final double REAL_POR_IENE = 0.035;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("-- Conversor de moedas --");
            System.out.println("As cotações são fixas e apenas para estudo.");
            System.out.print("Quantos reais você quer converter? ");
            double quantidade = scanner.nextDouble();
            if (quantidade < 0) {
                System.out.println("O valor não pode ser negativo.");
                return;
            }
            System.out.print("Converter para Dolar ou Yen? ");
            String moeda = scanner.next();

            if (moeda.equalsIgnoreCase("Dolar") || moeda.equalsIgnoreCase("Dólar")) {
                double resultado = quantidade / REAL_POR_DOLAR;
                System.out.printf("R$ %.2f equivalem a US$ %.2f%n", quantidade, resultado);
            } else if (moeda.equalsIgnoreCase("Yen") || moeda.equalsIgnoreCase("Iene")) {
                double resultado = quantidade / REAL_POR_IENE;
                System.out.printf("R$ %.2f equivalem a ¥ %.2f%n", quantidade, resultado);
            } else {
                System.out.println("Moeda não disponível.");
            }
        }
    }
}
