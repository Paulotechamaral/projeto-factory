import model.Personagem;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha seu pergonagem: ");
        System.out.println("1- Guerreiro");
        System.out.println("2- Mago");
        System.out.println("3- Arqueiro");

        int opcao = sc.nextInt();
        sc.nextLine();

        String tipo = "";

        switch (opcao) {
            case 1 -> tipo = "Guerreiro";
            case 2 -> tipo = "Mago";
            case 3 -> tipo = "Arqueiro";
            default -> {
                System.out.println("Opção invalida");
                return;
            }
        }

        Personagem personagem = PersonagemFactory.criarPersonagem(tipo);
        personagem.atacar();
        personagem.defender();
    }
}
