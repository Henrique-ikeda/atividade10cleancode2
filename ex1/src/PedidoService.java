public class PedidoService {
    public void fecharPedido(String cliente, double subtotal, double frete) {
        if (!pedidoValido(cliente, subtotal)) {
            System.out.println("Pedido inválido");
            return;
        }

        double total = calcularTotal(subtotal, frete);
        imprimirResumo(cliente, total);
    }

    private boolean pedidoValido(String cliente, double subtotal) {
        return cliente != null && !cliente.isBlank() && subtotal > 0;
    }

    private double calcularTotal(double subtotal, double frete) {
        return subtotal + frete;
    }

    private void imprimirResumo(String cliente, double total) {
        System.out.println("Cliente: " + cliente);
        System.out.println("Total: " + total);
    }
}

//A classe foi reorganizada colocando o método principal fecharPedido no topo e,
// logo abaixo, os métodos auxiliares na mesma ordem em que são chamados: validação, cálculo e impressão.
// Isso segue uma leitura de cima para baixo, permitindo entender primeiro o fluxo geral e depois os detalhes,
// deixando o código mais claro e fácil de manter.
