package interfaces;

import exceptions.LivroJaEmprestadoException;

public interface Emprestavel {

    void emprestar() throws LivroJaEmprestadoException;

    void devolver();
}