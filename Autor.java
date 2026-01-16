import java.util.ArrayList;
import java.util.List;

public class Autor {
    private int id;
    private String nome;
    private List<Livro> livros;

    public Autor(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public List<Livro> getLivros() { return livros; }
}
