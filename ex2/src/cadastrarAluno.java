public void cadastrarAluno(String nome, double nota1, double nota2) {

    String nomeFormatado = nome.trim().toUpperCase();

    double media = (nota1 + nota2) / 2;
    boolean aprovado = media >= 6;

    System.out.println("Aluno: " + nomeFormatado);
    System.out.println("Média: " + media);

    if (aprovado) {
        System.out.println("Situação: APROVADO");
    } else {
        System.out.println("Situação: REPROVADO");
    }

    System.out.println("Cadastro finalizado");
}

void main() {
}
// Foram adicionados espaços em branco para separar as etapas do código em blocos lógicos:
// preparação dos dados, cálculo e saída.
// Isso deixa mais fácil entender o que está acontecendo em cada parte, tornando a leitura mais organizada e intuitiva.
