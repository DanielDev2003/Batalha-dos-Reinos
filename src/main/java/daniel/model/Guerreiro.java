package daniel.model;

public class Guerreiro extends Peca {

    public Guerreiro(int posicaoX, int posicaoY, Jogador jogadorDono){
        super("Guerreiro", "G", posicaoX, posicaoY, jogadorDono);
    }

    //Guerreiro – move até 3 casas na vertical ou horizontal
    @Override
    public boolean podeMoverPara(int novoX, int novoY){
        if(Math.abs(novoX - getPosicaoX()) <= 3 && novoY == getPosicaoY() || 
           Math.abs(novoY - getPosicaoY()) <= 3 && novoX == getPosicaoX()){
            return true;
        }
        return false;
    }
}
