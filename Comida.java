public class Comida extends Produto {
    private boolean aquecido;

    public Comida(int id, String nome, double precoBase, boolean aquecido) {
        super(id, nome, precoBase);
        this.aquecido = aquecido;
    }

    public boolean isAquecido() {
        return aquecido;
    }

    public void setAquecido(boolean aquecido) {
        this.aquecido = aquecido;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() + (aquecido ? 2.0 : 0.0); 
    }
}
