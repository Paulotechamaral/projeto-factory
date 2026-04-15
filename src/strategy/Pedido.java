package strategy;

public class Pedido {

    private MetodoPagamento metodoPagamento;
    private double valor;

    public Pedido(double valor){
        this.valor = valor;
    }

    public void setMetodoPagamento(MetodoPagamento metodoPagamento){
        this.metodoPagamento = metodoPagamento;
    }
    public void realizarPagamento(){
        if (metodoPagamento == null){
            System.out.println("Nenhum metodo de pagamento selecionado");
            return;
        }

        metodoPagamento.pagar(valor);
    }
}
