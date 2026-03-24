package ingressoFilme;

public class Ingresso {

    private double valor;
    protected Filme filme;

    public Ingresso() {
    }

    public Ingresso(double valor, Filme filme) {
        this.valor = valor;
        this.filme = filme;
    }

    public Filme getFilme() {
        return filme; // retorna o objeto completo
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor do ingresso não pode ser negativo.");
        }
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Ingresso{" +
                "valor=" + valor +
                ", filme=" + filme.getNomeDoFilme() +
                ", exibicao=" + filme.getDubladoOuLegendado() +
                '}';
    }
}
