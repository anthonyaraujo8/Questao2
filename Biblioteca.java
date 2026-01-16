import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private int id;
    private String nome;
    private List<Copia> copias;

    public Biblioteca(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.copias = new ArrayList<>();
    }

    public void adicionarCopia(Copia copia) {
        copias.add(copia);
    }

    public List<Copia> getCopias() {
        return copias;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
}