public class RelatorioService {
    public void gerarRelatorio(
            String nomeCliente,
            String email,
            double valorTotal,
            double desconto,
            boolean clientePremium,
            boolean pagamentoEmDia
    ) {

        boolean condicaoEspecial =
                clientePremium
                        && pagamentoEmDia
                        && valorTotal > 1000
                        && desconto < 0.2;

        if (condicaoEspecial) {

            double valorFinal = valorTotal - (valorTotal * desconto);

            System.out.println(
                    "Relatório especial para: " + nomeCliente +
                            " | e-mail: " + email +
                            " | valor final: " + valorFinal
            );

        } else {

            System.out.println(
                    "Relatório padrão para: " + nomeCliente
            );
        }
    }
}
//Quebrei linhas muito longas, organizei os parâmetros e extraí a condição para uma variável,
// deixando o código mais fácil de ler na horizontal.
// Assim, evita “linhas gigantes” e fica mais claro entender cada parte sem esforço.