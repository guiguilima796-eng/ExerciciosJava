package ingressoFilme;

public class TestIngresso {
    static void main() {
        Filme avatar = new Filme("Avatar", DubladoOuLegendado.DUBLADO);

        // Família com desconto (mais de 3 pessoas)
        IngressoFamilia familiaGrande = new IngressoFamilia(50, avatar, 5);
        System.out.println(familiaGrande);

        // Família sem desconto (3 ou menos pessoas)
        IngressoFamilia familiaPequena = new IngressoFamilia(50, avatar, 2);
        System.out.println(familiaPequena);

        // Meia entrada
        IngressoMeiaEntrada ingressoMeia = new IngressoMeiaEntrada(100, avatar);
        System.out.println(ingressoMeia);
    }
}
