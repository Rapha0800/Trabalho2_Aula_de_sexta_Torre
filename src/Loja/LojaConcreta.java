package Loja;

import Entidade.Heroi;
import Itens.Armadura.Armaduras;
import Itens.Armas.Armas;
import Itens.Pocoes.Pocoes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LojaConcreta implements Loja {
    private List<Armas> armasDisponiveis;
    private List<Armaduras> armadurasDisponiveis;
    private List<Pocoes> pocoesDisponiveis;
    private Scanner scanner;

    public LojaConcreta() {
        this.armasDisponiveis = new ArrayList<>();
        this.armadurasDisponiveis = new ArrayList<>();
        this.pocoesDisponiveis = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        inicializarLoja();
    }

    private void inicializarLoja() {
        armasDisponiveis.add(new Armas("Espada Longa", 10, 50));
        armasDisponiveis.add(new Armas("Machado de Batalha", 15, 80));
        armasDisponiveis.add(new Armas("Cajado Mágico", 12, 60));
        
        armadurasDisponiveis.add(new Armaduras("Cota de Malha", 5, 20, 60));
        armadurasDisponiveis.add(new Armaduras("Armadura de Placas", 10, 40, 120));
        
        pocoesDisponiveis.add(new Pocoes("Poção Pequena", 30, 20));
        pocoesDisponiveis.add(new Pocoes("Poção Grande", 70, 50));
    }

    public void abrirLoja(Heroi heroi) {
        boolean naLoja = true;
        while (naLoja) {
            System.out.println("============================================");
            System.out.println(" BEM-VINDO A LOJA!");
            System.out.println(" Seu Dinheiro: " + heroi.getDinheiro() + " moedas");
            System.out.println(" 1. Comprar Armas");
            System.out.println(" 2. Comprar Armaduras");
            System.out.println(" 3. Comprar Poções");
            System.out.println(" 0. Sair da Loja");
            System.out.println("============================================");
            System.out.print("Escolha: ");
            
            int escolha = scanner.nextInt();
            switch (escolha) {
                case 1:
                    comprarArma(heroi);
                    break;
                case 2:
                    comprarArmadura(heroi);
                    break;
                case 3:
                    comprarPocao(heroi);
                    break;
                case 0:
                    naLoja = false;
                    System.out.println("Saindo da loja...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void comprarArma(Heroi heroi) {
        System.out.println("--- Armas ---");
        for (int i = 0; i < armasDisponiveis.size(); i++) {
            Armas a = armasDisponiveis.get(i);
            System.out.println((i + 1) + ". " + a.getNome() + " (Dano: " + a.getDano() + ") - Preço: " + a.getPreco());
        }
        System.out.println("0. Voltar");
        System.out.print("Escolha: ");
        int escolha = scanner.nextInt();
        
        if (escolha > 0 && escolha <= armasDisponiveis.size()) {
            Armas a = armasDisponiveis.get(escolha - 1);
            if (heroi.getDinheiro() >= a.getPreco()) {
                heroi.gastarDinheiro(a.getPreco());
                heroi.equiparArma(a);
                System.out.println("Voce comprou e equipou: " + a.getNome());
            } else {
                System.out.println("Dinheiro insuficiente!");
            }
        }
    }

    private void comprarArmadura(Heroi heroi) {
        System.out.println("--- Armaduras ---");
        for (int i = 0; i < armadurasDisponiveis.size(); i++) {
            Armaduras a = armadurasDisponiveis.get(i);
            System.out.println((i + 1) + ". " + a.getNome() + " (+Def: " + a.getBonusDefesa() + ", +Vida: " + a.getBonusVida() + ") - Preço: " + a.getPreco());
        }
        System.out.println("0. Voltar");
        System.out.print("Escolha: ");
        int escolha = scanner.nextInt();
        
        if (escolha > 0 && escolha <= armadurasDisponiveis.size()) {
            Armaduras a = armadurasDisponiveis.get(escolha - 1);
            if (heroi.getDinheiro() >= a.getPreco()) {
                heroi.gastarDinheiro(a.getPreco());
                heroi.equiparArmadura(a);
                System.out.println("Voce comprou e equipou: " + a.getNome());
            } else {
                System.out.println("Dinheiro insuficiente!");
            }
        }
    }

    private void comprarPocao(Heroi heroi) {
        System.out.println("--- Poções ---");
        for (int i = 0; i < pocoesDisponiveis.size(); i++) {
            Pocoes p = pocoesDisponiveis.get(i);
            System.out.println((i + 1) + ". " + p.getNome() + " (Cura: " + p.getCura() + ") - Preço: " + p.getPreco());
        }
        System.out.println("0. Voltar");
        System.out.print("Escolha: ");
        int escolha = scanner.nextInt();
        
        if (escolha > 0 && escolha <= pocoesDisponiveis.size()) {
            Pocoes p = pocoesDisponiveis.get(escolha - 1);
            if (heroi.getDinheiro() >= p.getPreco()) {
                heroi.gastarDinheiro(p.getPreco());
                heroi.adicionarPocao(p);
                System.out.println("Voce comprou: " + p.getNome());
            } else {
                System.out.println("Dinheiro insuficiente!");
            }
        }
    }
}
