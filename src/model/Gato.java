package model;

public class Gato extends Animal {
    private static final long serialVersionUID = 1L;

    public Gato() {}

    public Gato(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public String fazerSom() {
        return "Miau!";
    }
}