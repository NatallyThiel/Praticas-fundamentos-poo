//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500.00, 10);

        System.out.println("Estoque inicial: " + p1.getQuantEmEstoque());

        p1.vender(1);
        System.out.println("Estoque após vender 1: " + p1.getQuantEmEstoque());

        p1.vender(5);
        System.out.println("Estoque após vender 5: " + p1.getQuantEmEstoque());

        p1.vender();
        System.out.println("Estoque após vender 1: " + p1.getQuantEmEstoque());


    }
}