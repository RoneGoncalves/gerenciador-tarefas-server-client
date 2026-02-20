package client;

import java.util.Scanner;

public class MenuCliente {

    private final ClienteTarefas cliente;
    private final Scanner scanner;

    public MenuCliente(String host, int porta) {
        this.cliente = new ClienteTarefas(host, porta);
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        try {
            while (true) {
                exibirMenu();
                int opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> adicionar();
                    case 2 -> concluir();
                    case 3 -> remover();
                    case 4 -> listar("listar");
                    case 5 -> listar("pendentes");
                    case 6 -> buscarPorTitulo();
                    case 0 -> sair();
                    default -> System.out.println("Opção inválida.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void exibirMenu() {
        System.out.println("\n1 - Adicionar tarefa");
        System.out.println("2 - Concluir tarefa");
        System.out.println("3 - Remover tarefa");
        System.out.println("4 - Listar tarefas");
        System.out.println("5 - Listar pendentes");
        System.out.println("6 - Buscar por título");
        System.out.println("0 - Sair");
    }

    private void adicionar() {
        try {
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Descrição: ");
            String desc = scanner.nextLine();

            cliente.enviarComando("adicionar\\" + id + "\\" + titulo + "\\" + desc);
            System.out.println(cliente.lerResposta());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void concluir() {
        try {
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            cliente.enviarComando("concluir\\" + id);
            System.out.println(cliente.lerResposta());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void remover() {
        try {
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            cliente.enviarComando("remover\\" + id);
            System.out.println(cliente.lerResposta());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void listar(String comando) {
        try {
            cliente.enviarComando(comando);

            String resp;
            while (!(resp = cliente.lerResposta()).equals("FIM")) {
                System.out.println(resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void buscarPorTitulo() {
        try {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            cliente.enviarComando("buscar\\" + titulo);

            String resp;
            while (!(resp = cliente.lerResposta()).equals("FIM")) {
                System.out.println(resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sair() {
        try {
            cliente.fechar();
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}