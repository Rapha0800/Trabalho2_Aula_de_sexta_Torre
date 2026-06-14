package Herois.Curandeiro;

import Entidade.Heroi;

public class Lif extends Heroi {

    public Lif() {
        super("Lif", 40, 1, 12, 3, "Curandeiro");
    }

    @Override
    public void usarHabilidade() {
        System.out.println("Lif usa [Luz Divina]! Recupera 40 de vida!");
        this.setVida(this.getVida() + 40);
    }
}