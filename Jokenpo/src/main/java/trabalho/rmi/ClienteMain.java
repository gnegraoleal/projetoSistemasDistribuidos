package trabalho.rmi;

import trabalho.model.Opcao;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClienteMain {

    public static void main(String[] args) {

        try {

            Scanner scanner = new Scanner(System.in);

            Registry registry = //em localhost, substuituir por IP do servidor se for remoto
                    LocateRegistry.getRegistry("localhost", 1099);

            JogoRemote jogo =
                    (JogoRemote) registry.lookup("Jokenpo");

            System.out.println("Conectado ao servidor!");

            System.out.print("Informe o ID do jogador (1 ou 2): ");
            int idJogador = scanner.nextInt();

            System.out.println("""
                    Escolha:
                    1 - PEDRA
                    2 - PAPEL
                    3 - TESOURA
                    """);

            int escolha = scanner.nextInt();

            Opcao opcao = switch (escolha) {

                case 1 -> Opcao.PEDRA;
                case 2 -> Opcao.PAPEL;
                case 3 -> Opcao.TESOURA;

                default -> throw new IllegalArgumentException(
                        "Opção inválida. Escolha 1, 2 ou 3."
                );
            };

            System.out.println("Enviando jogada...");

            String resultado =
                    jogo.jogar(idJogador, opcao);

            System.out.println("\n=== RESULTADO ===");
            System.out.println(resultado);

        } catch (Exception e) {

            System.out.println("Erro no cliente:");

            e.printStackTrace();
        }
        
    }
}