package edu.br.imepac.builder;

public class Main {
    public static void main(String[] args) {
        CasaBuilder builder1 = new Casa2QuartosBuilder();
        Casa casa1 = builder1.getCasa();
        System.out.println("Casa1: " + casa1);

        CasaBuilder builder2 = new Casa2Quartos2BanheirosChurrasqueiraBuilder();
        DiretorCasa diretor = new DiretorCasa(builder2);
        Casa casa2 = diretor.construirCasaCompleta();
        System.out.println("Casa2: " + casa2);

        CasaBuilder dynamic = new Casa2QuartosBuilder()
                .buildBanheiros(3)
                .buildChurrasqueira(true);
        Casa casa3 = dynamic.getCasa();
        System.out.println("Casa3 (custom): " + casa3);
    }
}
