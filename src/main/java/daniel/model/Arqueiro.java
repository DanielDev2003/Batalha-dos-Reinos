package daniel.model;


public class Arqueiro extends Peca {

    public Arqueiro(int posicaoX, int posicaoY, Jogador jogadorDono){
        super("Arqueiro", "A", posicaoX, posicaoY, jogadorDono);
    }

    //Arqueiro – move até 2 casas nas diagonais
    @Override
    public boolean podeMoverPara(int novoX, int novoY){
        if(Math.abs(novoX - getPosicaoX()) == Math.abs(novoY - getPosicaoY()) &&
            Math.abs(novoX - getPosicaoX()) <= 2){
            return true;
        }
        return false;
    }
}
