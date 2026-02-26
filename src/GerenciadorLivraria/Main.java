package GerenciadorLivraria;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R Tolkien", 350);
        Livro livro2 = new Livro("As Crônicas de Gelo e Fogo", "J.R.R Martin", 450);

        System.out.println(livro1.exibirDetalhes());
        System.out.println("--------------");

        livro1.reservarLivro();
        livro1.devolverLivro();
        System.out.println("--------------");


        System.out.println(livro2.exibirDetalhes());
        livro2.reservarLivro();
        System.out.println("--------------");


        Livraria livraria = new Livraria();
        livraria.inserirLivro(livro1);
        livraria.inserirLivro(livro2);

        livraria.listarLivros();


        livraria.listarDispoveis();
    }
}
