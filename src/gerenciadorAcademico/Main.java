package gerenciadorAcademico;


public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Matheus", "matheus@teste.com");
        Aluno aluno2 = new Aluno("Milene", "milene@teste.com");

        Professor professor1 = new Professor("Juliano", "juliano@teste.com");

        System.out.println(aluno1.logar());
        System.out.println(professor1.logar());

        Turma turma1 = new Turma("1", "turma 01", professor1);

        turma1.inserirAluno(aluno1);
        turma1.inserirAluno(aluno2);

        turma1.listarAlunos();
    }
}