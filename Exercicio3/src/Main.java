import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do aluno: ");
        String nome1 = sc.nextLine();

        System.out.print("Digite a matrícula do aluno: ");
        int matricula1 = sc.nextInt();
        sc.nextLine(); // consome a quebra de linha deixada pelo nextInt

        System.out.println("Digite o curso do aluno: ");
        String curso1 = sc.nextLine();

        Aluno aluno1 = new Aluno(nome1, matricula1, curso1);

        System.out.println("\n=== Dados do aluno ===");
        System.out.println(aluno1);

    }
}