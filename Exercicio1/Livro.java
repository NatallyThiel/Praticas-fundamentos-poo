public class Livro {
    private String titulo;
    private String autor;
    private String anoPublicacao;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public Livro(String titulo){
        this.titulo = titulo;
    }

    public void exibirDados() {
        System.out.println("Título: " + titulo + ", Autor: " + autor);
    }

}
