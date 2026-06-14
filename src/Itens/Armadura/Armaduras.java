package Itens.Armadura;

public class Armaduras {
    private String nome;
    private int bonusDefesa;
    private int bonusVida;
    private int preco;

    public Armaduras(String nome, int bonusDefesa, int bonusVida, int preco) {
        this.nome = nome;
        this.bonusDefesa = bonusDefesa;
        this.bonusVida = bonusVida;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public int getBonusDefesa() { return bonusDefesa; }
    public int getBonusVida() { return bonusVida; }
    public int getPreco() { return preco; }

    @Override
    public String toString() {
        return nome + " (+Def: " + bonusDefesa + ", +Vida: " + bonusVida + ")";
    }
}
