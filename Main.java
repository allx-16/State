package State;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Flujo normal ===");
        Pedido pedido = new Pedido();
        pedido.mostrarEstado();

        pedido.procesar();
        pedido.mostrarEstado();

        pedido.enviar();
        pedido.mostrarEstado();

        pedido.entregar();
        pedido.mostrarEstado();

        // Intentar operación inválida
        pedido.cancelar();

        System.out.println("\n=== Pedido cancelado ===");
        Pedido pedido2 = new Pedido();
        pedido2.cancelar();
        pedido2.mostrarEstado();
        pedido2.procesar(); // inválido
        pedido2.enviar();   // inválido
    }
}
