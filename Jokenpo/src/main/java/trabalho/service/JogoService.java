package trabalho.service;


import trabalho.model.Opcao;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class JogoService {
    private Opcao jogadaJ1, jogadaJ2;
    private CountDownLatch latch = new CountDownLatch(2);

    public synchronized void registrarJogada(int idJogador, Opcao opcao){
        if(idJogador == 1){
            jogadaJ1 = opcao;
            latch.countDown();
        }else if(idJogador == 2){
            jogadaJ2 = opcao;
            latch.countDown();
        }

    }

    public String  aguardarLancamentos() throws InterruptedException{
        while (!latch.await(2, TimeUnit.SECONDS)) {
            System.out.println("Aguardando o outro jogador escolher...");
        }
        String resultado = calcularResultado();
        resetar();
        System.out.println("Partida Finalizada! Aguardando novas conexões");
        return resultado;
    }

    private String calcularResultado(){
        if(jogadaJ1 == jogadaJ2) return "Empate! Os dois jogaram" + jogadaJ1;
        else if((jogadaJ1 == Opcao.PEDRA   && jogadaJ2 == Opcao.TESOURA)  ||
                (jogadaJ1 == Opcao.PAPEL   && jogadaJ2 == Opcao.PEDRA) ||
                (jogadaJ1 == Opcao.TESOURA && jogadaJ2 == Opcao.PAPEL)){
            return "Jogador 1 Venceu! Escolha Jogador 1: " + jogadaJ1 + ". Escolha Jogador 2: " + jogadaJ2 + '.';
        }else{
            return "Jogador 2 Venceu! Escolha Jogador 1: " + jogadaJ1 + ". Escolha Jogador 2: " + jogadaJ2 + '.';
        }
    }

    private void resetar() {
        jogadaJ1 = null;
        jogadaJ2 = null;
        latch = new CountDownLatch(2);
    }
}
