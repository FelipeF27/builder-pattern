package edu.br.imepac.builder;

public interface CasaBuilder {
    CasaBuilder buildQuartos(int n);
    CasaBuilder buildBanheiros(int n);
    CasaBuilder buildChurrasqueira(boolean tem);
    Casa getCasa();
}
