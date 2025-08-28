//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Animal();

        animal1.setNome("Rex");
        animal1.setEspecie("Cachorro");

        System.out.println("O animal " + animal1.getNome() +
                " está dormindo " + animal1.dormir() +
                " \ne sua espécie é: " + animal1.getEspecie() +
                " \ne o som que o cachorro faz é: " + animal1.emitirSom());

    }
}