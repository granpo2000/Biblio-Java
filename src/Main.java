import java.util.ArrayList;
import java.util.Scanner;
import exceptions.LivroJaEmprestadoException;

import classes.*;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Livro> livros = new ArrayList<>();

    // Limpa a tela
    public static void limparTela() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    // Pausa o sistema
    public static void pausar() {
        System.out.println();
        System.out.println("Pressione ENTER para continuar...");
        scanner.nextLine();
    }

    // Cadastro de livros
    public static void cadastrarLivro() {

        limparTela();

        System.out.println("=== CADASTRO DE LIVRO ===");
        System.out.println("1 - Livro Físico");
        System.out.println("2 - Ebook");
        System.out.print("Escolha: ");

        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        if (tipo == 1) {

            System.out.print("Quantidade de páginas: ");
            int paginas = Integer.parseInt(scanner.nextLine());

            Livro livro = new LivroFisico(titulo, paginas);
            livros.add(livro);

        } else if (tipo == 2) {

            System.out.print("Tamanho em MB: ");
            double tamanho = Double.parseDouble(scanner.nextLine());

            Livro livro = new Ebook(titulo, tamanho);
            livros.add(livro);
        }

        System.out.println();
        System.out.println("Livro cadastrado com sucesso!");

        pausar();
    }

    // Lista completa
    public static void listarLivros() {

        limparTela();

        System.out.println("=== LISTA DE LIVROS ===");
        System.out.println();

        if (livros.isEmpty()) {

            System.out.println("Nenhum livro cadastrado.");

        } else {

            for (int i = 0; i < livros.size(); i++) {

                System.out.println("ID: " + i);

                livros.get(i).mostrarLivro();

                if (livros.get(i).isEmprestado()) {
                    System.out.println("Status: EMPRESTADO");
                } else {
                    System.out.println("Status: DISPONÍVEL");
                }

                System.out.println("--------------------------");
            }
        }

        pausar();
    }

    // Lista simples
    public static void listarLivrosRapido() {

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (int i = 0; i < livros.size(); i++) {
            System.out.println(i + " - " + livros.get(i).getTitulo());
        }

        System.out.println();
    }

    // Empréstimo
    public static void emprestarLivro() {

    limparTela();

    System.out.println("=== EMPRÉSTIMO DE LIVRO ===");
    System.out.println();

    listarLivrosRapido();

    if (livros.isEmpty()) {
        pausar();
        return;
    }

    try {

        System.out.print("Digite o ID do livro: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id == 99) {

            String texto = null;
            texto.length();
        }

        if (id >= 0 && id < livros.size()) {

            livros.get(id).emprestar();

        } else {

            System.out.println("ID inválido.");
        }

    } catch (exceptions.LivroJaEmprestadoException e) {

        System.out.println();
        System.out.println("===== EXCEÇÃO PERSONALIZADA =====");
        System.out.println(e.getMessage());

    } catch (Exception e) {

        System.out.println();
        System.out.println("===== ERRO INESPERADO =====");
        System.out.println(e.getMessage());

    } finally {

        System.out.println();
        System.out.println("===== Feito =====");
        System.out.println("Finalizando operação de empréstimo...");
    }

    pausar();
}

    // Devolução
    public static void devolverLivro() {

        limparTela();

        System.out.println("=== DEVOLUÇÃO DE LIVRO ===");
        System.out.println();

        listarLivrosRapido();

        if (livros.isEmpty()) {
            pausar();
            return;
        }

        System.out.print("Digite o ID do livro: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id >= 0 && id < livros.size()) {

            livros.get(id).devolver();

        } else {

            System.out.println("ID inválido.");
        }

        pausar();
    }

    public static void main(String[] args) {

        // Livros iniciais
        livros.add(new LivroFisico("Java Orientado a Objetos", 350));
        livros.add(new Ebook("Estruturas de Dados", 5.4));

        int opcao = 0;

        while (opcao != 5) {

            limparTela();

            System.out.println("===================================");
            System.out.println("      SISTEMA DE BIBLIOTECA");
            System.out.println("===================================");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Emprestar Livro");
            System.out.println("4 - Devolver Livro");
            System.out.println("5 - Sair");
            System.out.println("===================================");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:
                    cadastrarLivro();
                    break;

                case 2:
                    listarLivros();
                    break;

                case 3:
                    emprestarLivro();
                    break;

                case 4:
                    devolverLivro();
                    break;

                case 5:
                    limparTela();
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    pausar();
            }
        }

        scanner.close();
    }
}