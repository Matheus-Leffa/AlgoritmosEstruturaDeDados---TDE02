package gerenciadorAcademico;

public class Professor extends Pessoa{
    public Professor(String nome, String email) {
        super(nome, email);
    }

    @Override
    public String logar() {
        return "Professor logado";
    }
}
