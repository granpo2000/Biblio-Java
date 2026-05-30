package classes;

import interfaces.Emprestavel;
import exceptions.LivroJaEmprestadoException;

public class Livro implements Emprestavel {

    private String titulo;
    private boolean emprestado;

    public Livro(String titulo) {
        this.titulo = titulo;
        this.emprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    @Override
    public void emprestar() throws LivroJaEmprestadoException {

        if (emprestado) {

            throw new LivroJaEmprestadoException(
                    "Não é possível emprestar. O livro já está emprestado.");
        }

        emprestado = true;
        System.out.println("Livro emprestado com sucesso.");
    }

    @Override
    public void devolver() {

        emprestado = false;
        System.out.println("Livro devolvido com sucesso.");
    }

    public void mostrarLivro() {

        System.out.println("Livro: " + titulo);
    }
}