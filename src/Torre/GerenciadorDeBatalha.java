package Torre;

import Entidade.Boss;
import Entidade.Heroi;
import Entidade.Vilao;

import java.util.Scanner;

public class GerenciadorDeBatalha {

    private Scanner scanner;

    public GerenciadorDeBatalha() {
        this.scanner = new Scanner(System.in);
    }

    public boolean iniciarBatalha(Heroi heroi, Vilao vilao) {
        System.out.println("\nUM INIMIGO APARECEU! Voce esta lutando contra: " + vilao.getNome());
        
        while (!heroi.isMorto() && !vilao.isMorto()) {
            System.out.println("\n=============================");
            System.out.println(heroi.toString());
            System.out.println(vilao.toString());
            System.out.println("=============================");
            System.out.println("1. Atacar");
            System.out.println("2. Usar Habilidade");
            System.out.println("3. Usar Poção");
            System.out.print("Sua vez. Escolha sua acao: ");
            
            int escolha = scanner.nextInt();
            
            // Turno do Herói
            switch (escolha) {
                case 1:
                    int danoCausado = heroi.calcularDano();
                    System.out.println(heroi.getNome() + " ataca " + vilao.getNome() + " causando " + Math.max(0, danoCausado - vilao.getDefesa()) + " de dano!");
                    vilao.receberDano(danoCausado);
                    break;
                case 2:
                    heroi.usarHabilidade();
                    // Depois de usar habilidade ataca automaticamente ou as habilidades já são um ataque buffado
                    int danoHab = heroi.calcularDano();
                    System.out.println(heroi.getNome() + " ataca " + vilao.getNome() + " com habilidade, causando " + Math.max(0, danoHab - vilao.getDefesa()) + " de dano!");
                    vilao.receberDano(danoHab);
                    // Reset do dano para habilidades que dão buff no próximo ataque
                    if(heroi.getClasse().equals("Dano")) {
                        // Simples reset temporário
                        heroi.setDanoBase(heroi.getDanoBase() / 2); // Exemplo Rex ou Vort (reduzir buff)
                    }
                    break;
                case 3:
                    heroi.usarPocao();
                    break;
                default:
                    System.out.println("Ação inválida, perdeu o turno!");
            }

            // Verifica se o vilão morreu
            if (vilao.isMorto()) {
                System.out.println("\n>>> VOCE DERROTOU " + vilao.getNome() + " <<<");
                heroi.subirDeNivel();
                heroi.adicionarDinheiro(30);
                System.out.println("Voce ganhou 30 moedas!");
                return true;
            }

            // Turno do Vilão
            System.out.println("\nTurno do inimigo...");
            int danoRecebido = vilao.getDanoBase();
            System.out.println(vilao.getNome() + " ataca " + heroi.getNome() + " causando " + Math.max(0, danoRecebido - heroi.getDefesa()) + " de dano!");
            heroi.receberDano(danoRecebido);
            
            if (heroi.isMorto()) {
                System.out.println("\n>>> VOCE FOI DERROTADO! <<<");
                System.out.println("FIM DE JOGO.");
                System.exit(0);
                return false;
            }
        }
        return false;
    }
}
