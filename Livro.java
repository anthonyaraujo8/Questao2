import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Livro {
    private int id;
    private String titulo;
    private List<Autor> autores;
    private Editora editora;
    private List<Copia> copias;

    public Livro(int id, String titulo, Editora editora) {
        this.id = id;
        this.titulo = titulo;
        this.editora = editora;
        this.autores = new ArrayList<>();
        this.copias = new ArrayList<>();
        editora.adicionarLivro(this); // Associação: adiciona o livro à editora
    }

    public void adicionarAutor(Autor autor) {
        autores.add(autor);
        autor.adicionarLivro(this); // Associação bidirecional
    }

    public void adicionarCopia(Biblioteca biblioteca) {
        Copia copia = new Copia(this.copias.size() + 1, this, biblioteca); // Composição: cria Copia dentro de Livro
        copias.add(copia);
        biblioteca.adicionarCopia(copia); // Agregação: adiciona à biblioteca
    }

    public List<Copia> getCopiasDisponiveis() {
        List<Copia> disponiveis = new ArrayList<>();
        for (Copia copia : copias) {
            if ("Disponível".equals(copia.getStatus())) {
                disponiveis.add(copia);
            }
        }
        return disponiveis;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public List<Autor> getAutores() { return autores; }
    public Editora getEditora() { return editora; }
    public List<Copia> getCopias() { return copias; }
}