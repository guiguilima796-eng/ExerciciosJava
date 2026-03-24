package ingressoFilme;

public class IngressoMeiaEntrada extends Ingresso{

    private static final double DESCONTO = 2.0;

    public IngressoMeiaEntrada(double valor, Filme filme) {
        super(valor/DESCONTO, filme);
    }

    @Override
    public String toString() {
        return "IngressoMeiaEntrada{" +
                "valor=" + getValor() +
                ", filme=" + filme.getNomeDoFilme() +
                '}';
    }

}
