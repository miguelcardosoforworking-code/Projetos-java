import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("-- Simulador de lanchonete --");
            System.out.print("Olá, bem-vindo! Quer alguma coisa? (sim ou não): ");
            String escolha = scanner.next().toLowerCase();

            switch (escolha) {
                case "não", "nao" -> System.out.println("Ok, tenha um bom dia!");
                case "sim" -> {
                    System.out.println("Cardápio: Hamburguer | Casquinha | Cascão | Refrigerante");
                    System.out.print("O que vai querer? ");
                    String decisao = scanner.next();

                    if (decisao.equalsIgnoreCase("Hamburguer") || decisao.equalsIgnoreCase("Hambúrguer")) {
                        System.out.println("Obrigado! Tenha um bom lanche!");
                    } else if (decisao.equalsIgnoreCase("Casquinha")) {
                        System.out.println("Obrigado! Aproveite seu sorvete!");
                    } else if (decisao.equalsIgnoreCase("Cascão") || decisao.equalsIgnoreCase("Cascao")) {
                        System.out.println("Obrigado! Aproveite seu sorvete!");
                    } else if (decisao.equalsIgnoreCase("Refrigerante")) {
                        System.out.println("Obrigado! Bom refresco!");
                    } else {
                        System.out.println("Desculpe, não temos esse item no cardápio.");
                    }
                }
                default -> System.out.println("Opção inválida. Responda sim ou não.");
            }
        }
    }
}
