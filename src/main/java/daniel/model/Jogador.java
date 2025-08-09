package daniel.model;

import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private String nome;
    private List<Peca> pecas = new ArrayList<>();

    public Jogador(String nome){
        this.nome = nome;
    }

    public void adicionarPeca(Peca peca){
        pecas.add(peca);
    }

    public void removerPeca(Peca peca){
        pecas.remove(peca);
    }

    public void imprimirPecas(){
        for (int i = 0; i < pecas.size(); i++){
            Peca p = pecas.get(i);
            System.out.println(i + " - " + p.getNome() + " (" + p.getPosicaoX() + ", " + p.getPosicaoY() + ")");
        }
    } 

    public String getNome() {
        return nome;
    }

    public List<Peca> getPecas() {
        return pecas;
    }

    public Peca getPeca(int i){
        return pecas.get(i);
    }

    public boolean temPeca(){
        if(!pecas.isEmpty()){
            return true;
        }
        return false;
    }
    
}
