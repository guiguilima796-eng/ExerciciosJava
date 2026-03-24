package ingressoFilme;

public class Filme {
    private String nomeDoFilme;
    private DubladoOuLegendado dubladoOuLegendado;

    public Filme(String nomeDoFilme, DubladoOuLegendado dubladoOuLegendado) {
        this.nomeDoFilme = nomeDoFilme;
        this.dubladoOuLegendado = dubladoOuLegendado;
    }

    public String getNomeDoFilme() {
        return nomeDoFilme;
    }

    public void setNomeDoFilme(String nomeDoFilme) {
        if (nomeDoFilme == null || nomeDoFilme.isBlank()) {
            throw new IllegalArgumentException("Nome do filme não pode ser vazio.");
        }
        this.nomeDoFilme = nomeDoFilme;
    }

    public DubladoOuLegendado getDubladoOuLegendado() {
        return dubladoOuLegendado;
    }

    public void setDubladoOuLegendado(DubladoOuLegendado dubladoOuLegendado) {
        this.dubladoOuLegendado = dubladoOuLegendado;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "nomeDoFilme='" + nomeDoFilme + '\'' +
                ", dubladoOuLegendado=" + dubladoOuLegendado +
                '}';
    }
}
