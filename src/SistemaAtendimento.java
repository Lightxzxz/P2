import java.util.ArrayList;
import java.util.List;

public class SistemaAtendimento {

    private List<String> historico = new ArrayList<>();

    private Sector suporte = new CentralSuporte();
    private Sector lab = new LabProjetos();
    private Sector secretaria = new SecretariaAcademica();

    public void registrar(String setor, String usuario) {
        switch (setor.toLowerCase()) {
            case "suporte":
                suporte.registrarUsuario(usuario);
                break;
            case "lab":
                lab.registrarUsuario(usuario);
                break;
            case "secretaria":
                secretaria.registrarUsuario(usuario);
                break;
            default:
                System.out.println("Setor inválido!");
        }
    }

    public void atender(String setor) {
        Sector s = switch (setor.toLowerCase()) {
            case "suporte" -> suporte;
            case "lab" -> lab;
            case "secretaria" -> secretaria;
            default -> null;
        };

        if (s == null) {
            System.out.println("Setor inválido!");
            return;
        }

        String usuario = s.atenderUsuario();
        if (usuario != null) {
            historico.add(s.getNome() + ": " + usuario);
            System.out.println("Atendido: " + usuario);
        } else {
            System.out.println("Nenhum usuário para atender.");
        }
    }

    public void exibirEstados() {
        suporte.exibirEstado();
        lab.exibirEstado();
        secretaria.exibirEstado();
    }

    public void exibirUltimoAtendido() {
        if (historico.isEmpty()) {
            System.out.println("Nenhum atendimento realizado ainda.");
        } else {
            System.out.println("Último atendido: " + historico.get(historico.size() - 1));
        }
    }

    public void exibirHistorico() {
        System.out.println("Histórico:");
        historico.forEach(System.out::println);
    }
}
