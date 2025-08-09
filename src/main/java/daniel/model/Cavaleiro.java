package daniel.model;

public class Cavaleiro extends Peca{

    public Cavaleiro(int posicaoX, int posicaoY, Jogador jogadorDono){
        super("Cavaleiro", "C", posicaoX, posicaoY, jogadorDono);
    }

    //Cavaleiro – move em L (2x1 ou 1x2) como o cavalo do xadrez
    @Override
    public boolean podeMoverPara(int novoX, int novoY){
        if(Math.abs(novoX - getPosicaoX()) == 2 && Math.abs(novoY - getPosicaoY()) == 1 ||
            Math.abs(novoX - getPosicaoX()) == 1 && Math.abs(novoY - getPosicaoY()) == 2){
            return true;
        }
        return false;
    }
}
