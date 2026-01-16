import java.util.ArrayList;
import java.util.List;

public class Editora {
    private int id;
    private String nome;
    private List<Livro> livros;

    public Editora(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
}