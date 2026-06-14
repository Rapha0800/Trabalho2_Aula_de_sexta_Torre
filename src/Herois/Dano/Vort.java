package Herois.Dano;

import Entidade.Heroi;

public class Vort extends Heroi {

    public Vort(){
        super("Vort", 35, 1, 18, 3, "Dano");
    }

    @Override
    public void usarHabilidade() {
        System.out.println("Vort usa [Lâmina Sombria]! Causa um ferimento critico que ignora a defesa do inimigo!");
        // A lógica de ignorar defesa ou causar dano crítico será processada no GerenciadorDeBatalha.
        // Aqui podemos dar um buff no dano base temporariamente.
        this.setDanoBase(this.getDanoBase() + 10);
    }
}
