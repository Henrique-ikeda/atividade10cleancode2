public class AcessoService {
    public void verificarAcesso(boolean ativo, boolean admin, boolean mfaOk) {

        if (ativo) {

            if (admin) {

                if (mfaOk) {
                    System.out.println("Acesso administrativo liberado");
                } else {
                    System.out.println("Admin precisa confirmar MFA");
                }

            } else {
                System.out.println("Acesso comum liberado");
            }

        } else {
            System.out.println("Usuário inativo");
        }
    }
}
//Ajustei a identação para deixar claros os níveis de cada if, facilitando enxergar quem depende de quem.
// Isso melhora muito a leitura e evita confusão ao entender o fluxo das condições.
