package strategy;

public class PagamentoCartao implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        double acrescente = valor * 0.10;
        double valorFinal = valor + acrescente;

        System.out.println("Pagamento no cartão");
        System.out.println("Acrescimo de 10%." + acrescente);
        System.out.println("Valor final: R$" + valorFinal);
        System.out.println("Pagamento aprovado no cartão");
        return true;
    }
}
