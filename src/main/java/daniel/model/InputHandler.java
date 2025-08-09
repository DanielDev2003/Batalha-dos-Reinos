package daniel.model;

import java.util.Scanner;

public class InputHandler {
    private static Scanner scanner = new Scanner(System.in);

    public static String perguntaNomeJogador1() {
        System.out.print("Nome do Jogador 1: ");
        return scanner.nextLine();
    }
    public static String perguntaNomeJogador2() {
        System.out.print("Nome do Jogador 2: ");
        return scanner.nextLine();
    }

    public static int escolherPeca() {
        System.out.print("\nEscolha a peça pelo indice de 0-7: ");
        int escolha = scanner.nextInt();
        return escolha;
    }

    public static int escolherPosicaoX(){
        System.out.print("Nova posição X: ");
        int novoX = scanner.nextInt();
        return novoX;
    }

    public static int escolherPosicaoY(){
        System.out.print("Nova posição Y: ");
        int novoY = scanner.nextInt();
        return novoY;
    }

}
