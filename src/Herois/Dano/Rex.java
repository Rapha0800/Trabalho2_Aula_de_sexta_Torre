package Herois.Dano;

import Entidade.Heroi;

public class Rex extends Heroi {

    public Rex() {
        super("Rex", 40, 1, 15, 5, "Dano");
    }

    @Override
    public void usarHabilidade() {
        System.out.println("Rex usa [Golpe Feroz]! O proximo ataque causara o dobro de dano!");
        this.setDanoBase(this.getDanoBase() * 2); 
    }
}

