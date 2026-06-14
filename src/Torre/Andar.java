package Torre;

import Entidade.Boss;
import Entidade.Vilao;
import java.util.ArrayList;
import java.util.List;

public class Andar {
    private int numeroAndar;
    private List<Vilao> viloes;
    private Boss boss;

    public Andar(int numeroAndar, String nomeVilao, String nomeBoss, int baseNivel) {
        this.numeroAndar = numeroAndar;
        this.viloes = new ArrayList<>();
        
        // Atributos baseiam-se no nível do andar
        int vidaV = 20 + (baseNivel * 10);
        int danoV = 5 + (baseNivel * 3);
        int defV = 2 + (baseNivel * 2);

        this.viloes.add(new Vilao(nomeVilao + " 1", vidaV, baseNivel, danoV, defV));
        this.viloes.add(new Vilao(nomeVilao + " 2", vidaV, baseNivel, danoV, defV));
        this.viloes.add(new Vilao(nomeVilao + " 3", vidaV, baseNivel, danoV, defV));

        int vidaB = 50 + (baseNivel * 20);
        int danoB = 10 + (baseNivel * 5);
        int defB = 5 + (baseNivel * 3);
        this.boss = new Boss(nomeBoss, vidaB, baseNivel + 1, danoB, defB);
    }

    public int getNumeroAndar() { return numeroAndar; }
    public List<Vilao> getViloes() { return viloes; }
    public Boss getBoss() { return boss; }
}
