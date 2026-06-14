package Itens.Pocoes;

public class Pocoes {
    private String nome;
    private int cura;
    private int preco;

    public Pocoes(String nome, int cura, int preco) {
        this.nome = nome;
        this.cura = cura;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public int getCura() { return cura; }
    public int getPreco() { return preco; }

    @Override
    public String toString() {
        return nome + " (Cura: " + cura + ")";
    }
}
