package Herois.Curandeiro;

import Entidade.Heroi;

public class Alquime extends Heroi {

    public Alquime() {
        super("Alquime", 35, 1, 10, 4, "Curandeiro");
    }

    @Override
    public void usarHabilidade() {
        System.out.println("Alquime usa [Poção Revigorante]! Recupera 30 de vida!");
        this.setVida(this.getVida() + 30);
    }
}
