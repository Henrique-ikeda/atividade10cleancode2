public class PagamentoService {
    public void processarPagamento(double saldo, double valorCompra) {
        if (!temSaldo(saldo, valorCompra)) {
            System.out.println("Saldo insuficiente");
            return;
        }

        double saldoFinal = debitarSaldo(saldo, valorCompra);
        emitirRecibo(valorCompra);
        System.out.println("Saldo restante: " + saldoFinal);
    }

    private boolean temSaldo(double saldo, double valorCompra) {
        return saldo >= valorCompra;
    }

    private double debitarSaldo(double saldo, double valorCompra) {
        registrarLog("Débito realizado");
        return saldo - valorCompra;
    }

    private void registrarLog(String mensagem) {
        System.out.println("LOG: " + mensagem);
    }

    private void emitirRecibo(double valor) {
        System.out.println("Recibo emitido: R$" + valor);
    }
}
//Reorganizei os métodos deixando próximos aqueles que se relacionam diretamente no fluxo de execução.
// O método principal vem primeiro, seguido das funções que ele chama e, logo abaixo, as funções auxiliares dessas chamadas.
//  Isso deixa a leitura mais natural, como se fosse uma sequência lógica,
//  facilitando entender o código sem precisar ficar “pulando” pela classe.