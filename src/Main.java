public class Main {
    public static void main(String[] args) {

        SistemaAtendimento sistema = new SistemaAtendimento();

        sistema.registrar("suporte", "Ana");
        sistema.registrar("suporte", "Carlos");

        sistema.registrar("lab", "Marcos");
        sistema.registrar("lab", "João");

        sistema.registrar("secretaria", "Beatriz,3");
        sistema.registrar("secretaria", "Pedro,1");
        sistema.registrar("secretaria", "Lúcia,2");

        sistema.exibirEstados();

        sistema.atender("suporte");
        sistema.atender("lab");
        sistema.atender("secretaria");


        sistema.exibirUltimoAtendido();

        sistema.exibirHistorico();
    }
}
