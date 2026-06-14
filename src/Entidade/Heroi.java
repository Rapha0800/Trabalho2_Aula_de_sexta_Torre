package Entidade;

import Itens.Armadura.Armaduras;
import Itens.Armas.Armas;
import Itens.Pocoes.Pocoes;

import java.util.ArrayList;
import java.util.List;

public abstract class Heroi extends Entidade {

    private String classe;
    private Armas armaEquipada;
    private Armaduras armaduraEquipada;
    private List<Pocoes> inventarioPocoes;

    public Heroi(String nome, int vida, int nivel, int danoBase, int defesa, String classe) {
        super(nome, vida, nivel, danoBase, defesa);
        this.classe = classe;
        this.inventarioPocoes = new ArrayList<>();
    }

    public String getClasse() { return classe; }

    public Armas getArmaEquipada() { return armaEquipada; }
    public void equiparArma(Armas arma) { 
        this.armaEquipada = arma; 
    }

    public Armaduras getArmaduraEquipada() { return armaduraEquipada; }
    public void equiparArmadura(Armaduras armadura) { 
        if (this.armaduraEquipada != null) {
            // Remove o bônus da armadura anterior
            this.setDefesa(this.getDefesa() - this.armaduraEquipada.getBonusDefesa());
            this.setVidaMaxima(this.getVidaMaxima() - this.armaduraEquipada.getBonusVida());
        }
        this.armaduraEquipada = armadura; 
        if (armadura != null) {
            this.setDefesa(this.getDefesa() + armadura.getBonusDefesa());
            this.setVidaMaxima(this.getVidaMaxima() + armadura.getBonusVida());
            this.setVida(this.getVida() + armadura.getBonusVida()); // cura o bonus adicionado
        }
    }

    public List<Pocoes> getInventarioPocoes() { return inventarioPocoes; }
    public void adicionarPocao(Pocoes pocao) { this.inventarioPocoes.add(pocao); }
    public boolean usarPocao() {
        if (!inventarioPocoes.isEmpty()) {
            Pocoes p = inventarioPocoes.remove(0);
            this.setVida(this.getVida() + p.getCura());
            System.out.println("Voce usou uma pocao e recuperou " + p.getCura() + " de vida! Vida atual: " + this.getVida());
            return true;
        }
        System.out.println("Voce nao tem pocoes!");
        return false;
    }

    public int calcularDano() {
        int dano = this.getDanoBase();
        if (this.armaEquipada != null) {
            dano += this.armaEquipada.getDano();
        }
        return dano;
    }

    public void subirDeNivel() {
        this.setNivel(this.getNivel() + 1);
        this.setVidaMaxima(this.getVidaMaxima() + 15);
        this.setVida(this.getVidaMaxima());
        this.setDanoBase(this.getDanoBase() + 5);
        
        if (this.armaEquipada != null) {
            this.armaEquipada.subirNivelArma();
        }

        System.out.println("PARABENS! Voce subiu para o nivel " + this.getNivel() + "!");
        System.out.println("Sua vida aumentou e sua arma subiu de nivel.");
    }

    // Método abstrato que cada classe/herói implementará de forma única
    public abstract void usarHabilidade();
}
