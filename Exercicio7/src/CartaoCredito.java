public class CartaoCredito implements Pagamento{
    @Override
    public void processar(double valor) {
        System.out.println("Pagamento de " + valor + " realizado no cartão de crédito");
    }
}
