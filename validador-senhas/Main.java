import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean senhaValida = false;

        while (!senhaValida) {
            System.out.print("Digite uma senha: ");
            String senha = scanner.nextLine();

            boolean temMaiuscula = false;
            boolean temMinuscula = false;
            boolean temNumero = false;
            boolean tamanhoOk = senha.length() >= 8;

            int i = 0;
            while (i < senha.length()) {
                char c = senha.charAt(i);

                if (Character.isUpperCase(c)) {
                    temMaiuscula = true;
                } else if (Character.isLowerCase(c)) {
                    temMinuscula = true;
                } else if (Character.isDigit(c)) {
                    temNumero = true;
                }
                i++;
            }

            if (tamanhoOk && temMaiuscula && temMinuscula && temNumero) {
                senhaValida = true;
                System.out.println("Senha cadastrada com sucesso!");
            } else {
                System.out.println("\nSenha inválida! Verifique os requisitos pendentes:");
                if (!tamanhoOk) System.out.println("- Mínimo de 8 caracteres");
                if (!temMaiuscula) System.out.println("- Pelo menos 1 letra maiúscula");
                if (!temMinuscula) System.out.println("- Pelo menos 1 letra minúscula");
                if (!temNumero) System.out.println("- Pelo menos 1 número");
                System.out.println();
            }
        }

        scanner.close();
    }
}
