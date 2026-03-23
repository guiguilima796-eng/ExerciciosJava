package IngressoFilme;

public class Ingresso {

    private double valor;
    private Filme filme;

    public Ingresso(double valor, Filme filme) {
        this.valor = valor;
        this.filme = filme;
    }

    public String getFilme() {
        return filme.getNomeDoFilme();
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Ingresso{" +
                "valor=" + valor +
                '}';
    }
}
