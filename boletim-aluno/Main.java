import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o nome do aluno: ");
        String nomeAluno = scanner.nextLine();

        System.out.print("Informe a primeira nota: ");
        int primNota = scanner.nextInt();

        System.out.print("Informe a segunda nota: ");
        int seguNota = scanner.nextInt();

        System.out.print("Informe a terceira nota: ");
        int tercNota = scanner.nextInt();

        System.out.print("Informe a frequência do aluno (0 a 100): ");
        int frequencia = scanner.nextInt();

        double media = (double) (primNota + seguNota + tercNota) / 3;

        System.out.println("\nALUNO: " + nomeAluno);
        System.out.printf("MÉDIA: %.2f\n", media);
        System.out.println("FREQUÊNCIA: " + frequencia + "%");

        if (frequencia < 60) {
            System.out.println("STATUS: REPROVADO POR FALTA.");
        } else if (media >= 7) {
            System.out.println("STATUS: APROVADO!");
        } else {
            System.out.println("STATUS: REPROVADO POR NOTA.");
        }

        scanner.close();
    }
}
