package Herois.Tanque;

import Entidade.Heroi;

public class Bloom extends Heroi {

    public Bloom() {
        super("Bloom", 60, 1, 8, 10, "Tanque");
    }

    @Override
    public void usarHabilidade() {
        System.out.println("Bloom usa [Escudo de Gaia]! Aumenta a defesa em 15 pontos temporariamente!");
        this.setDefesa(this.getDefesa() + 15);
    }
}
