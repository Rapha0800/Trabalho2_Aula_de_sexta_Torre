package Tela;

import Entidade.Heroi;
import Herois.Curandeiro.Alquime;
import Herois.Curandeiro.Lif;
import Herois.Dano.Rex;
import Herois.Dano.Vort;
import Herois.Tanque.Bloom;
import Herois.Tanque.Hagnar;
import Itens.Armas.Armas;

import java.util.Scanner;

public class EscolhaDePersonagem {

    TelaMenu t = new TelaMenu();
    Scanner scanner = new Scanner(System.in);

    public Heroi escolherHeroi() {
        while (true) {
            System.out.println("---------------------------------------------");
            System.out.println("ESCOLHA DE PERSONAGEM");
            System.out.println("Escolha qual classe voce quer jogar:");
            System.out.println("1. Curandeiro");
            System.out.println("2. Dano");
            System.out.println("3. Tanque");
            System.out.println("0. Voltar ao Menu Principal");
            int classeEscolhida = t.lerint("Digite aqui: ");
            System.out.println("---------------------------------------------");

            if (classeEscolhida == 0) {
                return null; // Retorna para o Menu Principal
            }

            Heroi heroiSelecionado = null;

            while (true) {
                if (classeEscolhida == 1) {
                    heroiSelecionado = escolherCurandeiro();
                } else if (classeEscolhida == 2) {
                    heroiSelecionado = escolherDano();
                } else if (classeEscolhida == 3) {
                    heroiSelecionado = escolherTanque();
                } else {
                    System.out.println("Opção inválida!");
                    break; // Volta para escolha de classe
                }

                if (heroiSelecionado == null) {
                    break; // Voltou da escolha de herói, vai para escolha de classe
                }

                boolean armaEscolhida = false;
                while (true) {
                    System.out.println("\nEscolha sua arma inicial para " + heroiSelecionado.getNome() + ":");
                    System.out.println("1. Arma Basica (Dano: 5)");
                    System.out.println("2. Arma Pesada (Dano: 8, mas sem magia)");
                    System.out.println("0. Voltar a Escolha de Heroi");
                    int armaEsc = t.lerint("Digite aqui: ");
                    
                    if (armaEsc == 0) {
                        break; // Volta para a escolha de herói
                    } else if (armaEsc == 1) {
                        heroiSelecionado.equiparArma(new Armas("Arma Básica", 5, 0));
                        armaEscolhida = true;
                        break;
                    } else if (armaEsc == 2) {
                        heroiSelecionado.equiparArma(new Armas("Arma Pesada", 8, 0));
                        armaEscolhida = true;
                        break;
                    } else {
                        System.out.println("Opção inválida!");
                    }
                }

                if (armaEscolhida) {
                    return heroiSelecionado;
                }
                // Se arma não foi escolhida (0), volta ao menu de escolher herói daquela classe
            }
        }
    }

    private Heroi escolherCurandeiro() {
        while (true) {
            System.out.println("---------------------------------------------");
            System.out.println("CURANDEIRO");
            System.out.println("1. Alquime (Vida: 35, Habilidade: Poção Revigorante)");
            System.out.println("2. Lif (Vida: 40, Habilidade: Luz Divina)");
            System.out.println("0. Voltar");
            int escolhido = t.lerint("Escolha seu Curandeiro: ");
            System.out.println("---------------------------------------------");
            if (escolhido == 0) return null;
            if (escolhido == 1) return new Alquime();
            if (escolhido == 2) return new Lif();
            System.out.println("Opção inválida!");
        }
    }

    private Heroi escolherDano() {
        while (true) {
            System.out.println("---------------------------------------------");
            System.out.println("DANO");
            System.out.println("1. Rex (Vida: 40, Habilidade: Golpe Feroz)");
            System.out.println("2. Vort (Vida: 35, Habilidade: Lâmina Sombria)");
            System.out.println("0. Voltar");
            int escolhido = t.lerint("Escolha seu Heroi de Dano: ");
            System.out.println("---------------------------------------------");
            if (escolhido == 0) return null;
            if (escolhido == 1) return new Rex();
            if (escolhido == 2) return new Vort();
            System.out.println("Opção inválida!");
        }
    }

    private Heroi escolherTanque() {
        while (true) {
            System.out.println("---------------------------------------------");
            System.out.println("TANQUE");
            System.out.println("1. Bloom (Vida: 60, Habilidade: Escudo de Gaia)");
            System.out.println("2. Hagnar (Vida: 65, Habilidade: Fúria do Guardião)");
            System.out.println("0. Voltar");
            int escolhido = t.lerint("Escolha seu Tanque: ");
            System.out.println("---------------------------------------------");
            if (escolhido == 0) return null;
            if (escolhido == 1) return new Bloom();
            if (escolhido == 2) return new Hagnar();
            System.out.println("Opção inválida!");
        }
    }
}