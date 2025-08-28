public class Animal {
    private String nome;
    private String especie;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String emitirSom(){
        return "'Auuuuuuuuuuu!!!'";
    }

    public String dormir(){
        return "'zzzzzzzzzzzzzzzzzz...'";
    }
}
