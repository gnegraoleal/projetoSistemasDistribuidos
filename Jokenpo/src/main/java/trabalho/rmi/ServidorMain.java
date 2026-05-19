package trabalho.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServidorMain {

    public static void main(String[] args) {

        try {

            System.out.println("Iniciando servidor RMI...");

            JogoRemoteImpl jogo = new JogoRemoteImpl();

            Registry registry =
                    LocateRegistry.createRegistry(1099);

            registry.rebind("Jokenpo", jogo);

            System.out.println("Servidor pronto!");
            System.out.println("Aguardando jogadores...");

        } catch (Exception e) {

            System.out.println("Erro no servidor:");

            e.printStackTrace();
        }
    }
}