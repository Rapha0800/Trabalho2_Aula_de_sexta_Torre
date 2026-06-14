package Entidade;

public abstract class Entidade {

    private String nome;
    private int vida;
    private int vidaMaxima;
    private int nivel;
    private int danoBase;
    private int defesa;
    private int dinheiro;
    private int experiencia;

    public Entidade(String nome, int vida, int nivel, int danoBase, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.nivel = nivel;
        this.danoBase = danoBase;
        this.defesa = defesa;
        this.dinheiro = 0;
        this.experiencia = 0;
    }

    // GETTERS
    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getNivel() { return nivel; }
    public int getDanoBase() { return danoBase; }
    public int getDefesa() { return defesa; }
    public int getDinheiro() { return dinheiro; }
    public int getExperiencia() { return experiencia; }

    // SETTERS
    public void setNome(String nome) { this.nome = nome; }
    public void setVida(int vida) { 
        this.vida = vida; 
        if (this.vida > this.vidaMaxima) this.vida = this.vidaMaxima;
        if (this.vida < 0) this.vida = 0;
    }
    public void setVidaMaxima(int vidaMaxima) { this.vidaMaxima = vidaMaxima; }
    public void setNivel(int nivel) { this.nivel = nivel; }
    public void setDanoBase(int danoBase) { this.danoBase = danoBase; }
    public void setDefesa(int defesa) { this.defesa = defesa; }
    public void setDinheiro(int dinheiro) { this.dinheiro = dinheiro; }
    public void setExperiencia(int experiencia) { this.experiencia = experiencia; }

    public void adicionarDinheiro(int valor) { this.dinheiro += valor; }
    public void gastarDinheiro(int valor) { this.dinheiro -= valor; }
    public void receberDano(int dano) {
        int danoReal = Math.max(0, dano - this.defesa);
        this.vida -= danoReal;
        if (this.vida < 0) this.vida = 0;
    }

    public boolean isMorto() {
        return this.vida <= 0;
    }

    @Override
    public String toString() {
        return nome + " (Nível " + nivel + " | Vida: " + vida + "/" + vidaMaxima + ")";
    }
}
