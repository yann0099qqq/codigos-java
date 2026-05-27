public class Bebida extends Produto {
    private String tamanho;

    public Bebida(int id, String nome, double precoBase, String tamanho) {
        super(id, nome, precoBase);
        this.tamanho = tamanho;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public double calcularPrecoFinal() {
        double adicional = 0.0;
        switch (tamanho.toLowerCase()) {
            case "médio":
                adicional = 1.0;
                break;
            case "grande":
                adicional = 2.0;
                break;
        }
        return getPrecoBase() + adicional;
    }
}
