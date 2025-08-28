public class Produto {
    private String nome;
    private double preco;
    private int quantEmEstoque;

    public Produto(String nome, double preco, int quantEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantEmEstoque = quantEmEstoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantEmEstoque() {
        return quantEmEstoque;
    }

    public void setQuantEmEstoque(int quantEmEstoque) {
        this.quantEmEstoque = quantEmEstoque;
    }

    public void vender(int quantidade){
        int result = 0;
        if (quantidade > 0){
            result = quantEmEstoque - quantidade;
            quantEmEstoque -= quantidade;

        }else{
            System.out.println("Quantidade inválida!");
        }
    }

    public void vender() {
        vender(1);
    }


}
