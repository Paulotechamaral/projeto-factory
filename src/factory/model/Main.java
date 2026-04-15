package factory.model;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha seu pergonagem: ");
        System.out.println("1- factory.model.Guerreiro");
        System.out.println("2- factory.model.Mago");
        System.out.println("3- factory.model.Arqueiro");

        int opcao = sc.nextInt();
        sc.nextLine();

        String tipo = "";

        switch (opcao) {
            case 1 -> tipo = "factory.model.Guerreiro";
            case 2 -> tipo = "factory.model.Mago";
            case 3 -> tipo = "factory.model.Arqueiro";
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
