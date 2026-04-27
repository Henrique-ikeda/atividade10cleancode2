public class MatriculaService {
    public void matricular(String nome, double nota, boolean docsOk, boolean vaga) {

        if (!nomeValido(nome)) {
            System.out.println("Nome inválido");
            return;
        }

        String nomeFormatado = formatarNome(nome);

        if (!docsOk) {
            System.out.println("Documentação pendente");
            return;
        }

        if (!vaga) {
            System.out.println("Sem vaga disponível");
            return;
        }

        double notaFinal = calcularNotaFinal(nota);

        salvar(nomeFormatado, notaFinal);
        enviarEmail(nomeFormatado, notaFinal);
    }

    private boolean nomeValido(String nome) {
        return nome != null && !nome.isBlank();
    }

    private String formatarNome(String nome) {
        return nome.trim().toUpperCase();
    }

    private double calcularNotaFinal(double nota) {
        return nota + calcularBonus(nota);
    }

    private double calcularBonus(double nota) {
        if (nota >= 8) {
            return 0.5;
        }
        return 0.0;
    }

    private void salvar(String nome, double notaFinal) {
        log("Salvando matrícula");
        System.out.println("Matrícula de " + nome + " salva com nota " + notaFinal);
    }

    private void enviarEmail(String nome, double notaFinal) {
        System.out.println(
                "E-mail enviado para " + nome +
                        " com nota final " + notaFinal
        );
    }

    private void log(String msg) {
        System.out.println("LOG: " + msg);
    }
}

//Reorganizei o código deixando o método principal mais limpo e direto,
// separei responsabilidades (validação, formatação, regra de negócio e saída),
// agrupei métodos por afinidade e aproximei os que se relacionam. Também quebrei linhas longas,
// melhorei a identação e eliminei ifs aninhados usando retornos antecipados, o que deixou o fluxo mais claro e fácil de entender.
