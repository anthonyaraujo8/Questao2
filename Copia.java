import java.util.Date;

public class Copia {
    private int id;
    private Livro livro;
    private Biblioteca biblioteca;
    private String status;

    public Copia(int id, Livro livro, Biblioteca biblioteca) {
        this.id = id;
        this.livro = livro;
        this.biblioteca = biblioteca;
        this.status = "Disponível";
    }

    public void emprestar() {
        this.status = "Emprestado";
    }

    public void devolver() {
        this.status = "Disponível";
    }

    // Getters
    public int getId() { return id; }
    public Livro getLivro() { return livro; }
    public Biblioteca getBiblioteca() { return biblioteca; }
    public String getStatus() { return status; }
}
