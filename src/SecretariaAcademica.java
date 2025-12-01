import java.util.PriorityQueue;

public class SecretariaAcademica extends AbstractSector {

    private PriorityQueue<UsuarioPrioritario> filaPrioridade = new PriorityQueue<>();

    public SecretariaAcademica() {
        super("Secretaria Acadêmica");
    }

    @Override
    public void registrarUsuario(String usuario) {
        String[] partes = usuario.split(",");
        filaPrioridade.offer(new UsuarioPrioritario(partes[0], Integer.parseInt(partes[1])));
    }

    @Override
    public String atenderUsuario() {
        UsuarioPrioritario u = filaPrioridade.poll();
        return u == null ? null : u.toString();
    }

    @Override
    public void exibirEstado() {
        System.out.println(nome + ": " + filaPrioridade);
    }
    
    private static class UsuarioPrioritario implements Comparable<UsuarioPrioritario> {
        String nome;
        int prioridade;

        public UsuarioPrioritario(String nome, int prioridade) {
            this.nome = nome;
            this.prioridade = prioridade;
        }

        @Override
        public int compareTo(UsuarioPrioritario o) {
            return Integer.compare(this.prioridade, o.prioridade);
        }

        @Override
        public String toString() {
            return nome + "(p=" + prioridade + ")";
        }
    }
}
