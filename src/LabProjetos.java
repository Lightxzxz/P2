import java.util.ArrayDeque;
import java.util.Deque;

public class LabProjetos extends AbstractSector {

    private Deque<String> pilha = new ArrayDeque<>();

    public LabProjetos() {
        super("Laboratório de Projetos");
    }

    @Override
    public void registrarUsuario(String usuario) {
        pilha.push(usuario);
    }

    @Override
    public String atenderUsuario() {
        return pilha.poll();
    }

    @Override
    public void exibirEstado() {
        System.out.println(nome + ": " + pilha);
    }
}
