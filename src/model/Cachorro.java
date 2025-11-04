package model;

public class Cachorro extends Animal {
    private static final long serialVersionUID = 1L;

    public Cachorro() {}

    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public String fazerSom() {
        return "Au au!";
    }
}