package daniel.controller;

import daniel.model.InputHandler;
import daniel.model.Jogador;
import daniel.model.Peca;
import daniel.model.TabuleiroPecas;

public class Jogo {

    private TabuleiroPecas tabuleiroPecas = new TabuleiroPecas();
    private Jogador jogador1;
    private Jogador jogador2;

    public void run(){
        System.out.println("================BEM VINDO A BATALHA DOS REINOS================\n");
        jogador1 = new Jogador(InputHandler.perguntaNomeJogador1());
        jogador2 = new Jogador(InputHandler.perguntaNomeJogador2());

        tabuleiroPecas.posicionarPecas(jogador1, 0);
        tabuleiroPecas.posicionarPecas(jogador2, 7);

        Jogador atual = jogador1;

        while (jogador1.temPeca() && jogador2.temPeca()) {

            tabuleiroPecas.mostrarTabuleiro();

            System.out.println("\nTurno de " + atual.getNome());

            atual.imprimirPecas();

            int pecaEscolhida = InputHandler.escolherPeca();
            Peca selecionada = atual.getPeca(pecaEscolhida);

            int novoX = InputHandler.escolherPosicaoX();
            int novoY = InputHandler.escolherPosicaoY();

            if (!tabuleiroPecas.posicaoValidaTabuleiro(novoX, novoY)) {
                continue; //volta para o inicio do loop
            }

            if (selecionada.podeMoverPara(novoX, novoY)) {
                Peca destino = tabuleiroPecas.getTabuleiroPecas()[novoX][novoY];

                if (destino != null) {
                    if (destino.getJogadorDono() != atual) {
                        destino.removerPeca(destino);
                        System.out.println("Peça inimiga eliminada!");
                    } else {
                        System.out.println("Você não pode capturar sua própria peça!");
                        continue;
                    }
                }

                tabuleiroPecas.getTabuleiroPecas()[selecionada.getPosicaoX()][selecionada.getPosicaoY()] = null;
                selecionada.moverPara(novoX, novoY);
                tabuleiroPecas.getTabuleiroPecas()[novoX][novoY] = selecionada;
                atual = (atual == jogador1) ? jogador2 : jogador1;

            }else {
                System.out.println("Movimento inválido!");
            } 
        }

        System.out.println("\nFim do jogo!");
        if (jogador1.temPeca()) {
            System.out.println(jogador1.getNome() + " venceu!");
        } else {
            System.out.println(jogador2.getNome() + " venceu!");
        }
    }

    
}
