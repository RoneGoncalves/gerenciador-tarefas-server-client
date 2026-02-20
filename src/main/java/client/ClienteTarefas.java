package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteTarefas {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public ClienteTarefas(String host, int porta) {
        try {
            socket = new Socket(host, porta);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enviarComando(String comando) {
        out.println(comando);
    }

    public String lerResposta() throws IOException {
        return in.readLine();
    }

    public void fechar() throws IOException {
        socket.close();
    }
}

