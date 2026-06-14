package Main;

import Entidade.Heroi;
import Entidade.Vilao;
import Loja.Loja;
import Loja.LojaConcreta;
import Tela.EscolhaDePersonagem;
import Tela.TelaMenu;
import Torre.Andar;
import Torre.GerenciadorDeBatalha;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        TelaMenu t = new TelaMenu();

        while (true) {
            int digitacao = t.MenuPrincipal();

            if (digitacao == 1) {
                iniciarJogo();
            } else if (digitacao == 2) {
                t.MenuComoJogar();
            } else {
                System.out.println("Saindo do jogo...");
                System.exit(0);
            }
        }
    }

    private static void iniciarJogo() {
        EscolhaDePersonagem telaEscolha = new EscolhaDePersonagem();
        Heroi heroi = telaEscolha.escolherHeroi();

        if (heroi == null) {
            return; // Usuario escolheu voltar ao menu principal
        }

        System.out.println("\nVOCE ESCOLHEU: " + heroi.getNome() + "!");
        System.out.println("Sua jornada na Torre Indestrutivel comeca agora.\n");

        List<Andar> andares = new ArrayList<>();
        andares.add(new Andar(1, "Goblin Pequeno", "Rei Goblin", 1));
        andares.add(new Andar(2, "Esqueleto Mago", "Lorde Esqueleto", 2));
        andares.add(new Andar(3, "Orc Furioso", "Chefe Orc", 3));
        andares.add(new Andar(4, "Golem de Pedra", "Gigante de Pedra", 4));
        andares.add(new Andar(5, "Demônio Menor", "Lorde Demônio", 5));
        andares.add(new Andar(6, "Cavaleiro Caído", "Dragão Negro (Último Chefão)", 6));

        GerenciadorDeBatalha batalha = new GerenciadorDeBatalha();
        Loja loja = new LojaConcreta();

        for (Andar andar : andares) {
            System.out.println("\n============================================");
            System.out.println("  VOCE CHEGOU AO ANDAR " + andar.getNumeroAndar());
            System.out.println("============================================");

            // Batalhas contra vilões comuns
            for (Vilao vilao : andar.getViloes()) {
                boolean venceu = batalha.iniciarBatalha(heroi, vilao);
                if (!venceu) return; // Se morreu, sai do jogo atual e volta ao menu (na vdd Gerenciador faz System.exit(0))
            }

            // Batalha contra o Boss
            System.out.println("\n============================================");
            System.out.println("  ATENÇÃO! O BOSS DO ANDAR APARECEU!");
            System.out.println("============================================");
            boolean venceuBoss = batalha.iniciarBatalha(heroi, andar.getBoss());
            if (!venceuBoss) return;

            System.out.println("\nParabéns! Voce limpou o Andar " + andar.getNumeroAndar() + "!");
            heroi.adicionarDinheiro(100);
            System.out.println("Bonus de 100 moedas por limpar o andar.");

            if (andar.getNumeroAndar() < 6) {
                // Abre a loja
                loja.abrirLoja(heroi);
            }
        }

        System.out.println("\n============================================");
        System.out.println("              PARABÉNS!              ");
        System.out.println(" VOCÊ DERROTOU A TORRE INDESTRUTÍVEL!");
        System.out.println("============================================");
        System.exit(0);
    }
}