public class Aluno {
    public String nome;
    public int matricula;
    public String curso;

    public Aluno(String nome, int matricula, String curso) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Aluno: " +
                "nome= " + nome +
                ", matrícula= " + matricula +
                ", curso= " + curso;
    }
}
