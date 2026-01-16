import java.util.Date;

public class Reserva {
    private int id;
    private Usuario usuario;
    private Livro livro;
    private Date dataSolicitacao;
    private Date dataExpiracao;
    private String status;

    public Reserva(int id, Usuario usuario, Livro livro, Date dataSolicitacao, Date dataExpiracao) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataSolicitacao = dataSolicitacao;
        this.dataExpiracao = dataExpiracao;
        this.status = "Ativa";
        usuario.fazerReserva(this); // Associação: adiciona à lista do usuário
    }

    public void cancelar() {
        this.status = "Cancelada";
    }

    public boolean verificarExpiracao() {
        return new Date().after(dataExpiracao);
    }

    // Getters
    public int getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public Livro getLivro() { return livro; }
    public Date getDataSolicitacao() { return dataSolicitacao; }
    public Date getDataExpiracao() { return dataExpiracao; }
    public String getStatus() { return status; }
}