package client;

public class Main {
    public static void main(String[] args) {
        MenuCliente menu = new MenuCliente("localhost", 12345);
        menu.iniciar();
    }
}
