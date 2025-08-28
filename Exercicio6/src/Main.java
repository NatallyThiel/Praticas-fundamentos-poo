//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Retangulo ret = new Retangulo(5, 3); // base=5, altura=3
        System.out.println("Área do Retângulo: " + ret.calcularArea());

        Circulo circ = new Circulo(4); // raio=4
        System.out.println("Área do Círculo: " + circ.calcularArea());
    }
}