package GerenciadorLivraria;

public class Livraria {
    private Livro[] livros;
    private int tamanho;

    public Livraria() {
        livros = new Livro[50];
        this.tamanho = 0;
    }

    public void inserirLivro(Livro livro){
        if(tamanho < livros.length){
            livros[tamanho] = livro;
            tamanho++;
        }
    }

    public void listarLivros(){
        for(Livro livro : livros){
            if(livro != null){
                System.out.println(livro.exibirDetalhes());
                System.out.println("-----------");
            }
        }
    }

    public void listarDispoveis(){
        System.out.println("Livros disponíveis: ");
        for(Livro livro : livros){
            if(livro != null && livro.isDisponibilidade()){
                System.out.println(livro.exibirDetalhes());
            }
        }
    }
}
