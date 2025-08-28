//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pagamento[] pagamentos = new Pagamento[2];
        pagamentos[0] = new CartaoCredito();
        pagamentos[1] = new Pix();

        double valor = 150.0;

        for (Pagamento linha : pagamentos) {
            linha.processar(valor);
        }
    }
}