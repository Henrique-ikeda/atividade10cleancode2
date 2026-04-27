public class UsuarioUtils {
    public String formatarNome(String nome) {
        return nome.trim().toUpperCase();
    }

    public String formatarCPF(String cpf) {
        return cpf.replace(".", "").replace("-", "");
    }

    public String formatarTelefone(String telefone) {
        return telefone
                .replace("(", "")
                .replace(")", "")
                .replace("-", "")
                .replace(" ", "");
    }

    public void enviarEmailBoasVindas(String email) {
        System.out.println("Enviando e-mail para " + email);
    }

    public void enviarNotificacao(String mensagem) {
        System.out.println("Notificação: " + mensagem);
    }

    public void registrarAcesso(String usuario) {
        System.out.println("Acesso registrado para " + usuario);
    }
}

//Agrupei os métodos por afinidade, separando os de formatação dos de comunicação e registro.
// Isso deixa o código mais organizado, porque funções que fazem coisas parecidas ficam juntas,
// facilitando encontrar e entender cada parte sem misturar responsabilidades diferentes.
