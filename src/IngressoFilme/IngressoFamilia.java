package IngressoFilme;

public class IngressoFamilia extends Ingresso {
    private int numeroDePessoas;

    public IngressoFamilia(double valor,Filme filme, int numeroDePessoas) {
        super(numeroDePessoas > 3 ? valor * numeroDePessoas * 0.95 : valor * numeroDePessoas,filme);
        this.numeroDePessoas = numeroDePessoas;
    }

    @Override
    public String toString() {
        return "IngressoFamilia{" +
                "numeroDePessoas=" + numeroDePessoas +"valor=" + getValor() +
                "Filme="+getFilme()+
                "Valor="+getValor()+'}';
    }
}