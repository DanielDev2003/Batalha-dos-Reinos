package daniel.model;

public class TabuleiroPecas {
    private Peca[][] tabuleiroPecas;
    
    public TabuleiroPecas(){
        this.tabuleiroPecas = new Peca[8][8];
    }

    public Peca[][] getTabuleiroPecas() {
        return tabuleiroPecas;
    }

    //Esse metodo precisa ser retadorado, o ideal seria crair as peças primeiros e depois atribuilas a um jogador.
    public void posicionarPecas(Jogador jogador, int coluna) {
        jogador.adicionarPeca(new Guerreiro(0, coluna, jogador));//jogador pode ser mudado, n deveria estar aqui.
        jogador.adicionarPeca(new Guerreiro(3, coluna, jogador));
        jogador.adicionarPeca(new Guerreiro(5, coluna, jogador));
        jogador.adicionarPeca(new Guerreiro(7, coluna, jogador));

        jogador.adicionarPeca(new Arqueiro(2, coluna, jogador));
        jogador.adicionarPeca(new Arqueiro(4, coluna, jogador));

        jogador.adicionarPeca(new Cavaleiro(1, coluna, jogador));
        jogador.adicionarPeca(new Cavaleiro(6, coluna, jogador));

        
        for (Peca p : jogador.getPecas()) {
            tabuleiroPecas[p.getPosicaoX()][p.getPosicaoY()] = p;
        }
    }

    public void mostrarTabuleiro() {
        System.out.println("\n  0 1 2 3 4 5 6 7");
        for (int i = 0; i < 8; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 8; j++) {
                if (tabuleiroPecas[i][j] != null) {
                    System.out.print(tabuleiroPecas[i][j].getSimbolo() + " ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    public boolean posicaoValidaTabuleiro(int novoX, int novoY){
        if(novoX >= 0 && novoX <8 && novoY >=0 && novoY < 8){
            return true;
        }
        System.out.println("Posição inválida!");
        return false;
    }
}
