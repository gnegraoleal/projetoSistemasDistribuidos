package trabalho.rmi;

import trabalho.model.Opcao;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface JogoRemote extends Remote {

    String jogar(int idJogador, Opcao opcao)
            throws RemoteException, InterruptedException;

}