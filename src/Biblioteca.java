import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();

    // --------- CADASTROS ---------

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // --------- LISTAGENS ---------

    public void listarLivros() {
        livros.forEach(System.out::println);
    }

    public void listarUsuarios() {
        usuarios.forEach(System.out::println);
    }

    // --------- STREAMS ---------

    public List<Livro> buscarPorTitulo(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .collect(Collectors.toList());
    }

    public List<Livro> filtrarPorAutor(String autor) {
        return livros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Livro> ordenarPorAno() {
        return livros.stream()
                .sorted(Comparator.comparingInt(Livro::getAnoPublicacao))
                .collect(Collectors.toList());
    }

    public Map<String, List<Livro>> agruparPorAutor() {
        return livros.stream()
                .collect(Collectors.groupingBy(Livro::getAutor));
    }

    // --------- EMPRÉSTIMO ---------

    public void emprestarLivro(String titulo, Usuario usuario)
            throws LivroIndisponivelException {

        Livro livro = livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (livro.isEmprestado()) {
            throw new LivroIndisponivelException("Livro já está emprestado!");
        }

        livro.setEmprestado(true);
        System.out.println(usuario.getNome() + " emprestou: " + livro.getTitulo());
    }

    public void devolverLivro(String titulo) {
        livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .ifPresent(l -> l.setEmprestado(false));
    }

    // --------- SERIALIZAÇÃO ---------

    public void salvarDados() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("storage.dat"))) {

            oos.writeObject(livros);
            oos.writeObject(usuarios);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void carregarDados() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("storage.dat"))) {

            livros = (List<Livro>) ois.readObject();
            usuarios = (List<Usuario>) ois.readObject();

        } catch (Exception e) {
            System.out.println("Nenhum dado salvo encontrado.");
        }
    }

    // --------- EXTRAS ---------

    public List<Livro> livrosDisponiveis() {
        return livros.stream()
                .filter(l -> !l.isEmprestado())
                .collect(Collectors.toList());
    }

    public List<Livro> livrosEmprestados() {
        return livros.stream()
                .filter(Livro::isEmprestado)
                .collect(Collectors.toList());
    }
}