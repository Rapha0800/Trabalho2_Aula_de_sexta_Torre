package Entidade;

public class Boss extends Vilao {
    public Boss(String nome, int vida, int nivel, int danoBase, int defesa) {
        super(nome, vida, nivel, danoBase, defesa);
    }

    @Override
    public String toString() {
        return "[BOSS] " + super.toString();
    }
}
