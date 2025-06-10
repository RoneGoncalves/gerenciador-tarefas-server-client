import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTarefas extends Thread {
    ServerSocket serverSocket;

    public ServidorTarefas() {
        serverSocket = new ServerSocket(12345);
    }

    @Override
    public void run() {
        while (true) {
            GerenciadorTarefas gerenciadorTarefas = new GerenciadorTarefas();
            Socket socket = null;
            try {
                socket = serverSocket.accept();
                System.out.println("Nova conexão realizada no servidor");

                Socket socketConectado = socket;
                new Thread(() -> {
                    try (BufferedReader in = new BufferedReader(new InputStreamReader(socketConectado.getInputStream()))) {

                        String linha;
                        while ((linha = in.readLine()) != null) {
                            String[] partes = linha.split(("\\\\"));
                            String comando = partes[0];
                            switch (comando) {
                                case "concluir":
                                    if (partes.length < 2) {
                                        break;
                                    }
                                    int idConcluir = Integer.parseInt(partes[1]);
                                    if (gerenciadorTarefas.concluirTarefa(idConcluir)) {
                                        System.out.println("Tarefa concluída.");
                                    }
                                    break;
                                default:
                                    System.out.println("Comando não reconhecido.");
                            }
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }).start();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
