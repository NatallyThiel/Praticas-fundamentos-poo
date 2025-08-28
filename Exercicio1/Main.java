import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o título do primeiro livro: ");
        String titulo1 = sc.nextLine();
        Livro livro1 = new Livro(titulo1);

        System.out.println("Digite o título do segundo livro:");
        String titulo2 = sc.nextLine();
        System.out.println("Digite o autor do segundo livro:");
        String autor2 = sc.nextLine();
        Livro livro2 = new Livro(titulo2, autor2);

        System.out.println("\n=== Dados dos Livros ===");
        livro1.exibirDados();
        livro2.exibirDados();
    }
}