package Itens.Armas;

public class Armas {
    private String nome;
    private int dano;
    private int nivelArma;
    private int preco;

    public Armas(String nome, int dano, int preco) {
        this.nome = nome;
        this.dano = dano;
        this.nivelArma = 1;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public int getDano() { return dano; }
    public int getNivelArma() { return nivelArma; }
    public int getPreco() { return preco; }

    public void subirNivelArma() {
        this.nivelArma++;
        this.dano += 5; // Aumenta o dano ao subir de nível
    }

    @Override
    public String toString() {
        return nome + " (Nv." + nivelArma + ") - Dano: " + dano;
    }
}
