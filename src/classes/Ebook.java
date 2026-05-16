package classes;

public class Ebook extends Livro {

    private double tamanhoMB;

    public Ebook(String titulo, double tamanhoMB) {
        super(titulo);
        this.tamanhoMB = tamanhoMB;
    }

    @Override
    public void mostrarLivro() {
        System.out.println("E-book: " + getTitulo());
        System.out.println("Tamanho: " + tamanhoMB + " MB");
    }
}