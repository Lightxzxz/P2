import java.util.LinkedList;
import java.util.Queue;

public class CentralSuporte extends AbstractSector {

    private Queue<String> fila = new LinkedList<>();

    public CentralSuporte() {
        super("Central de Suporte");
    }

    @Override
    public void registrarUsuario(String usuario) {
        fila.offer(usuario);
    }

    @Override
    public String atenderUsuario() {
        return fila.poll();
    }

    @Override
    public void exibirEstado() {
        System.out.println(nome + ": " + fila);
    }
}
