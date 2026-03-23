package IngressoFilme;

public class TestIngresso {
    static void main() {
        Filme avatar = new Filme("Avatar",DubladoOuLegendado.DUBLADO);
        IngressoFamilia ingressoFamilia1 = new IngressoFamilia(50,avatar,5);
        System.out.println(ingressoFamilia1);
    }
}
