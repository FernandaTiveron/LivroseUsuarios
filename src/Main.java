public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.carregarDados();

        Usuario u1 = new Usuario("Fernanda", "fer@gmail.com");
        Usuario u2 = new Usuario("João", "joao@gmail.com");

        Livro l1 = new Livro("Java Básico", "Autor A", 2010);
        Livro l2 = new Livro("Streams Java", "Autor B", 2020);
        Livro l3 = new Livro("POO Avançado", "Autor A", 2015);

        biblioteca.cadastrarUsuario(u1);
        biblioteca.cadastrarUsuario(u2);

        biblioteca.cadastrarLivro(l1);
        biblioteca.cadastrarLivro(l2);
        biblioteca.cadastrarLivro(l3);

        biblioteca.listarLivros();

        try {
            biblioteca.emprestarLivro("Java Básico", u1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nLivros disponíveis:");
        biblioteca.livrosDisponiveis().forEach(System.out::println);

        biblioteca.salvarDados();
    }
}