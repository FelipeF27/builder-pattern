package edu.br.imepac.builder;

public class Casa {
    private final int quartos;
    private final int banheiros;
    private final boolean churrasqueira;

    public Casa(int quartos, int banheiros, boolean churrasqueira) {
        this.quartos = quartos;
        this.banheiros = banheiros;
        this.churrasqueira = churrasqueira;
    }

    public int getQuartos() {
        return quartos;
    }

    public int getBanheiros() {
        return banheiros;
    }

    public boolean hasChurrasqueira() {
        return churrasqueira;
    }

    @Override
    public String toString() {
        return "Casa{" +
                "quartos=" + quartos +
                ", banheiros=" + banheiros +
                ", churrasqueira=" + churrasqueira +
                '}';
    }
}
