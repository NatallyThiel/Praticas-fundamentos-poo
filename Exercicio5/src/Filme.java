public class Filme {
    private String titulo;
    private String diretor;
    private int duracao;

    public Filme() {
        this.titulo = "";
        this.diretor = "";
        this.duracao = 0;
    }

    public Filme(String titulo, String diretor, int duracao) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracao = duracao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return "Filme: " +
                "Título= " + titulo +
                ", Diretor= " + diretor +
                ", Duração= " + duracao + " minutos";
    }
}
