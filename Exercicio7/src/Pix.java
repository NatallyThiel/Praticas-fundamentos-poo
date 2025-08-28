public class Pix implements Pagamento{
    @Override
    public void processar(double valor) {
        System.out.println("Pagamento de " + valor + " realizado via Pix");
    }
}
