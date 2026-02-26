package gerenciadorAcademico;

public class Turma {
    private String id;
    private String nome;
    private Professor professor;
    private Aluno[] alunosMatriculados;
    private int tamanho;

    public Turma(String id, String nome, Professor professor) {
        this.id = id;
        this.nome = nome;
        this.professor = professor;
        alunosMatriculados = new Aluno[50];
        this.tamanho = 0;
    }

    public void inserirAluno(Aluno aluno){
        if(tamanho < alunosMatriculados.length){
            alunosMatriculados[tamanho] = aluno;
            tamanho++;
        }

    }

    public void listarAlunos(){
        System.out.println("Alunos da turma: " + this.nome);
        for(Aluno aluno : alunosMatriculados){
            if(aluno != null){
                System.out.println(aluno);
            }
        }
    }

}
