package strategy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        Pedido pedido = new Pedido(valor);

        System.out.println("Escolha o método de pagamento");
        System.out.println("1. Dinheiro");
        System.out.println("2. Cartão");
        System.out.println("3. Pix");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                pedido.setMetodoPagamento(new PagamentoDinheiro());
                break;

            case 2:
                pedido.setMetodoPagamento(new PagamentoCartao());
                break;

            case 3:
                pedido.setMetodoPagamento(new PagamentoPix());
                break;

            default:
                System.out.println("Opção invalida!");
                return;
        }

        pedido.realizarPagamento();

        sc.close();
    }
}
