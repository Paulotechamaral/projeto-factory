package strategy;

public class PagamentoDinheiro implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        double desconto = valor * 0.10;
        double valorFinal = valor - desconto;

        System.out.println("Pagamento em dinheiro");
        System.out.println("Desconto de 10% aplicado: R$" + desconto);
        System.out.println("Valor final: R$-" + valorFinal);
        return false;
    }
}
