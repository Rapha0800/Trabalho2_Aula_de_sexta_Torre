package Herois.Tanque;

import Entidade.Heroi;

public class Hagnar extends Heroi {

    public Hagnar() {
        super("Hagnar", 65, 1, 9, 12, "Tanque");
    }

    @Override
    public void usarHabilidade() {
        System.out.println("Hagnar usa [Fúria do Guardião]! Recupera 20 de vida e aumenta a defesa em 5!");
        this.setVida(this.getVida() + 20);
        this.setDefesa(this.getDefesa() + 5);
    }
}