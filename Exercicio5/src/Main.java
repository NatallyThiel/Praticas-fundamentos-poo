//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Filme filme1 = new Filme();
        filme1.setTitulo("O Senhor dos Anéis");
        filme1.setDiretor("Peter Jackson");
        filme1.setDuracao(201);

        Filme filme2 = new Filme("Inception", "Christopher Nolan", 148);

        // Exibir dados
        System.out.println(filme1);
        System.out.println(filme2);
    }
}