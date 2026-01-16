import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class Usuario {
    private int id;
    private String nome;
    private List<Reserva> reservas;
    private List<Emprestimo> emprestimos;

    public Usuario(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.reservas = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void fazerReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
}
