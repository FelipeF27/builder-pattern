package edu.br.imepac.builder;

public class Casa2Quartos2BanheirosChurrasqueiraBuilder implements CasaBuilder {
    private int quartos;
    private int banheiros;
    private boolean churrasqueira;

    public Casa2Quartos2BanheirosChurrasqueiraBuilder() {
        this.quartos = 2;
        this.banheiros = 2;
        this.churrasqueira = true;
    }

    @Override
    public CasaBuilder buildQuartos(int n) {
        this.quartos = n;
        return this;
    }

    @Override
    public CasaBuilder buildBanheiros(int n) {
        this.banheiros = n;
        return this;
    }

    @Override
    public CasaBuilder buildChurrasqueira(boolean tem) {
        this.churrasqueira = tem;
        return this;
    }

    @Override
    public Casa getCasa() {
        return new Casa(quartos, banheiros, churrasqueira);
    }
}
