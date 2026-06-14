package Tela;

import java.util.Scanner;

public class TelaMenu {

    static Scanner ler = new Scanner(System.in);

    public int lerint(String msg)
    {
        System.out.print(msg);
        return ler.nextInt();
    }

    public String lerString(String msg)
    {
        System.out.print(msg);
        return ler.next();
    }


    public int MenuPrincipal()
    {
        System.out.println("--------------------------------------------");
        System.out.println("MENU");
        System.out.println("1. Começar Jogo");
        System.out.println("2. Como Jogar");
        System.out.println("0. Sair");
        int digitar = lerint("Digite aqui: ");
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println();


        return digitar;
    }

    public void MenuComoJogar()
    {
        System.out.println("--------------------------------------------");
        System.out.println("COMO JOGAR?");
        System.out.println(" -1- Escolha o seu personagem que voce ira jogar até o final do jogo");
        System.out.println("  OBS: Cada heroi possui sua habilidade e sua classe");
        System.out.println();
        System.out.println(" -2- Escolha qual arma voce ira cameçar");
        System.out.println("  OBS: Cada heroi vai possuir 2 armas e basta voce escolher");
        System.out.println();
        System.out.println(" -3- Seu objetivo e chegar no topo da torre e derrotar o ultimo chefao");
        System.out.println();
        System.out.println(" -4- Cada vez que voce derrota uma torre seu nivel é aumentado e voce ganha dinheiro");
        System.out.println();
        System.out.println(" -5- Voce tera direito a comprar com dinheiro itens na loja apos terminar a torre");
        System.out.println("  OBS: Na loja tera itens como: pocoes, armas ou armaduras ");
        System.out.println();
        System.out.println(" -6- E comprando os itens ");
        System.out.println();
        String digitar = lerString("Apos ler tudo digite ok que voltaremos para o menu: ");
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println();

    }





}
