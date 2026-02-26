package GerenciadorLivraria;

public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean disponibilidade;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.disponibilidade = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public boolean isDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public String exibirDetalhes(){
        return "Titulo: " + titulo +
                "\nAutor: " + autor +
                "\nNumero de Páginas: " + numeroPaginas +
                "\nDisponibilidade: " + disponibilidade;
    }

    public void reservarLivro(){
        if(this.disponibilidade){
            disponibilidade = false;
            System.out.println("Reserva do livro " + this.titulo +" confirmada!");
        }else{
            System.out.println("Este livro está indisponível!");
        }

    }

    public void devolverLivro(){
        if(!this.disponibilidade){
            disponibilidade = true;
            System.out.println("Devolução do livro " + this.titulo +" confirmada!");
        }
    }


}
