import java.util.Date;

// Importações das classes do projeto (opcional, mas recomendado para clareza)
// import Biblioteca;
// import Copia;
// import Editora;
// import Emprestimo;
// import Livro;
// import Reserva;
// import Usuario;

public class Main {
    public static void main(String[] args) {
        // Criar entidades
        Editora editora = new Editora(1, "Editora ABC");
        Autor autor = new Autor(1, "João Autor");
        Livro livro = new Livro(1, "Livro Exemplo", editora);
        livro.adicionarAutor(autor);

        Biblioteca biblioteca = new Biblioteca(1, "Biblioteca Central");
        livro.adicionarCopia(biblioteca); // Cria cópia e agrega à biblioteca

        Usuario usuario = new Usuario(1, "Maria Silva");

        // Fazer reserva
        Reserva reserva = new Reserva(1, usuario, livro, new Date(), new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000)); // Expira em 7 dias

        // Fazer empréstimo (usando primeira cópia disponível)
        Copia copiaDisponivel = livro.getCopiasDisponiveis().get(0);
        Emprestimo emprestimo = new Emprestimo(1, usuario, copiaDisponivel, new Date());

        // Simular devolução
        emprestimo.devolver();
        System.out.println("Multa: R$" + emprestimo.calcularMulta());
        System.out.println("Status da cópia: " + copiaDisponivel.getStatus());
    }
}
