import java.util.Scanner;

public class MenuDeOpcoes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;
        String frase;

        do {
            System.out.println("\nOpção 1: Continuar.\nOpção 2: Sair.");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("Digite uma palavra ou uma frase:");
                frase = scanner.nextLine();
                System.out.println("Você escreveu: " + frase);
            }
        } while (opcao == 1);

        System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");

        scanner.close();
    }
}
