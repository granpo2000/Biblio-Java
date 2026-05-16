package classes;

public class LivroFisico extends Livro {

    private int paginas;

    public LivroFisico(String titulo, int paginas) {
        super(titulo);
        this.paginas = paginas;
    }

    @Override
    public void mostrarLivro() {
        System.out.println("Livro Físico: " + getTitulo());
        System.out.println("Páginas: " + paginas);
    }
}