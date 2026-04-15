package strategy;

public class PagamentoPix implements MetodoPagamento{
    @Override
    public boolean pagar(double valor){
        double desconto = valor * 0.10;
        double valorFinal = valor - desconto;

        System.out.println("Desconto de 10% aplicado para pix: R$" + desconto);
        System.out.println("Valor final: R$" + valorFinal);
        System.out.println("Pagando: R$" + valorFinal);
        return true;

    }
}
