import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class ServidorTarefas extends Thread {

    private ServerSocket serverSocket;
    private GerenciadorTarefas gerenciadorTarefas = new GerenciadorTarefas();

    public ServidorTarefas() {
        try {
            serverSocket = new ServerSocket(12345);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        while (true) {
            try {
                Socket socket = serverSocket.accept();
                System.out.println("Nova conexão realizada no servidor");

                new Thread(() -> tratarCliente(socket)).start();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void tratarCliente(Socket socket) {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );
                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true
                )
        ) {
            String linha;

            while ((linha = in.readLine()) != null) {

                String[] partes = linha.split("\\\\");
                String comando = partes[0];

                switch (comando) {

                    case "adicionar":
                        if (partes.length < 4) {
                            out.println("Erro: dados insuficientes");
                            break;
                        }

                        int id = Integer.parseInt(partes[1]);
                        String titulo = partes[2];
                        String descricao = partes[3];

                        Tarefa tarefa = new Tarefa(titulo, descricao, id);
                        gerenciadorTarefas.adicionarTarefa(tarefa);

                        out.println("Tarefa adicionada com sucesso");
                        break;

                    case "listar":
                        if (gerenciadorTarefas.listarTarefas().isEmpty()) {
                            out.println("Nenhuma tarefa cadastrada");
                            out.println("FIM");
                            break;
                        }

                        gerenciadorTarefas.listarTarefas()
                                .forEach(t -> out.println(t.toString()));

                        out.println("FIM");
                        break;

                    case "concluir":
                        if (partes.length < 2) {
                            out.println("Erro: id não informado");
                            break;
                        }

                        int idConcluir = Integer.parseInt(partes[1]);
                        if (gerenciadorTarefas.concluirTarefa(idConcluir)) {
                            out.println("Tarefa concluída com sucesso");
                        } else {
                            out.println("Tarefa não encontrada");
                        }
                        break;

                    case "remover":
                        if (partes.length < 2) {
                            out.println("Erro: id não informado");
                            break;
                        }

                        int idRemover = Integer.parseInt(partes[1]);
                        if (gerenciadorTarefas.removerTarefa(idRemover)) {
                            out.println("Tarefa removida com sucesso");
                        } else {
                            out.println("Tarefa não encontrada");
                        }
                        break;

                    case "pendentes":
                        List<Tarefa> pendentes = gerenciadorTarefas.listarTarefasPendentes();

                        if (pendentes.isEmpty()) {
                            out.println("Nenhuma tarefa pendente");
                            out.println("FIM");
                            break;
                        }

                        pendentes.forEach(t -> out.println(t.toString()));
                        out.println("FIM");
                        break;

                    case "buscar":
                        if (partes.length < 2) {
                            out.println("Erro: título não informado");
                            break;
                        }

                        List<Tarefa> resultado = gerenciadorTarefas.buscarPorTitulo(partes[1]);

                        if (resultado.isEmpty()) {
                            out.println("Nenhuma tarefa encontrada");
                            out.println("FIM");
                            break;
                        }

                        resultado.forEach(t -> out.println(t.toString()));
                        out.println("FIM");
                        break;

                    default:
                        out.println("Comando não reconhecido");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
