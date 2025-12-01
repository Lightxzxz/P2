public abstract class AbstractSector implements Sector {

    protected String nome;

    public AbstractSector(String nome) {
        this.nome = nome;
    }

    @Override
    public String getNome() {
        return nome;
    }
}
