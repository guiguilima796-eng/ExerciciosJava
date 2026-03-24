package ingressoFilme;

public class IngressoFamilia extends Ingresso {

    private static final int MINIMO_PARA_DESCONTO = 3;
    private static final double DESCONTO_FAMILIA = 0.95;
    private int numeroDePessoas;

    public IngressoFamilia(double valor, Filme filme, int numeroDePessoas) {
        if (numeroDePessoas <= 0) {
            throw new IllegalArgumentException("Número de pessoas deve ser maior que zero.");
        }
        super(calcularValor(valor, numeroDePessoas), filme);
        this.numeroDePessoas = numeroDePessoas;
    }

    private static double calcularValor(double valor, int numeroDePessoas) {
        double total = valor * numeroDePessoas;
        return numeroDePessoas > MINIMO_PARA_DESCONTO ? total * DESCONTO_FAMILIA : total;
    }

    @Override
    public String toString() {
        return "IngressoFamilia{" +
                "numeroDePessoas=" + this.numeroDePessoas +
                ", valor=" + getValor() +
                ", Filme="+filme.getNomeDoFilme()+
                '}';
    }
}

