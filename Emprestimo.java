import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Date;

public class Emprestimo {
    private int id;
    private Usuario usuario;
    private Copia copia;
    private Date dataRetirada;
    private Date dataDevolucao;
    private String status;

    public Emprestimo(int id, Usuario usuario, Copia copia, Date dataRetirada) {
        this.id = id;
        this.usuario = usuario;
        this.copia = copia;
        this.dataRetirada = dataRetirada;
        this.dataDevolucao = null;
        this.status = "Ativo";
        copia.emprestar(); // Atualiza status da cópia
        usuario.getEmprestimos().add(this); // Associação: adiciona à lista do usuário
    }

    public void devolver() {
        this.dataDevolucao = new Date();
        this.status = "Devolvido";
        copia.devolver(); // Atualiza status da cópia
    }

    public double calcularMulta() {
        // Simulação: multa de R$1 por dia de atraso (exemplo simples)
        if (dataDevolucao != null && dataDevolucao.after(dataRetirada)) {
            long diff = dataDevolucao.getTime() - dataRetirada.getTime();
            long dias = diff / (1000 * 60 * 60 * 24);
            return dias > 7 ? (dias - 7) * 1.0 : 0; // Atraso após 7 dias
        }
        return 0;
    }

    public int getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public Copia getCopia() { return copia; }
    public Date getDataRetirada() { return dataRetirada; }
    public Date getDataDevolucao() { return dataDevolucao; }
    public String getStatus() { return status; }
}
// (Removido bloco duplicado)