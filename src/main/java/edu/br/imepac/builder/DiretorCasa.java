package edu.br.imepac.builder;

public class DiretorCasa {
    private CasaBuilder builder;

    public DiretorCasa(CasaBuilder builder) {
        this.builder = builder;
    }

    public void setBuilder(CasaBuilder builder) {
        this.builder = builder;
    }

    public Casa construirCasaBasica() {
        return builder.buildQuartos(2)
                .buildBanheiros(1)
                .buildChurrasqueira(false)
                .getCasa();
    }

    public Casa construirCasaCompleta() {
        return builder.buildQuartos(2)
                .buildBanheiros(2)
                .buildChurrasqueira(true)
                .getCasa();
    }
}
