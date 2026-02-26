package gerenciadorAcademico;

public class Aluno extends Pessoa{
    public Aluno(String nome, String email) {
        super(nome, email);
    }

    @Override
    public String logar() {
        return "Aluno logado";
    }
}
