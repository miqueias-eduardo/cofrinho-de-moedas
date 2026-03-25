public abstract class Moeda {
    private double valor;
    private String tipoMoeda;

    protected Moeda(double valor, String tipoMoeda) {
        this.valor = valor;
        this.tipoMoeda = tipoMoeda;

    }

    protected abstract String info();

    protected abstract double converter();

    public double getValor() {
        return valor;
    }

    public String getTipoMoeda() {
        return tipoMoeda;
    }

    // Sobrescreve o método toString para retornar as informações da moeda
    public String toString() {
        return info();
    }

}

// subclasses da classe Moeda;

class Real extends Moeda {

    protected Real(double valor) {
        super(valor, "Real");
    }

    protected String info() {
        return String.format("%.2f %s", getValor(), getTipoMoeda());
    }

    protected double converter() {
        return getValor();
    }
}

class Dolar extends Moeda {

    protected Dolar(double valor) {
        super(valor, "Dolar");
    }

    protected String info() {
        return String.format("%.2f %s", getValor(), getTipoMoeda());
    }

    protected double converter() {
        return getValor() * 5.35;
    }
}

class Euro extends Moeda {

    protected Euro(double valor) {
        super(valor, "Euro");
    }

    protected String info() {
        return String.format("%.2f %s", getValor(), getTipoMoeda());
    }

    protected double converter() {
        return getValor() * 6.20;
    }
}