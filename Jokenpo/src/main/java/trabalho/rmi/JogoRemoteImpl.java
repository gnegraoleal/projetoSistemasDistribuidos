package trabalho.rmi;

import trabalho.model.Opcao;
import trabalho.service.JogoService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class JogoRemoteImpl extends UnicastRemoteObject
        implements JogoRemote {

    private JogoService jogoService;

    public JogoRemoteImpl() throws RemoteException {
        super();
        jogoService = new JogoService();
    }

    @Override
    public synchronized String jogar(int idJogador, Opcao opcao)
            throws RemoteException, InterruptedException {

        System.out.println("Jogador "
                + idJogador
                + " escolheu: "
                + opcao);

        jogoService.registrarJogada(idJogador, opcao);

        return jogoService.aguardarLancamentos();
    }
}