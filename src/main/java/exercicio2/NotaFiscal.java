package exercicio2;

public class NotaFiscal {

    private String nomeCliente;
    private String emailCliente;
    private double valor;
    private TipoNotaFiscal tipo;

    public NotaFiscal(String nomeCliente, String emailCliente, double valor, TipoNotaFiscal tipo) {
        this.nomeCliente = nomeCliente;
        this.emailCliente = emailCliente;
        this.valor = valor;
        this.tipo = tipo;
    }

    public void enviarPorEmail(String email, String conteudo) {
        System.out.println("Enviando email para: " + email);
        System.out.println("Conteúdo:\n" + conteudo);
    }

    public void processar() {
        validarEmail();

        imprimirCabecalhoTipo();
        imprimirNota();

        enviarPorEmail(emailCliente, gerarConteudoNota());
    }

    private void validarEmail() {
        if (emailCliente == null || !emailCliente.contains("@")) {
            System.out.println("Email inválido. Falha no envio.");
        }
    }

    private void imprimirCabecalhoTipo() {
        switch (tipo) {
            case SIMPLES -> System.out.println("Nota fiscal simples");
            case COM_IMPOSTO -> System.out.println("Nota fiscal com imposto");
            default -> System.out.println("Tipo desconhecido");
        }
    }

    private void imprimirNota() {
        System.out.println("--- NOTA FISCAL ---");
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Tipo: " + obterDescricaoTipo());
        System.out.println("---------------------");
    }

    private String obterDescricaoTipo() {
        return switch (tipo) {
            case SIMPLES -> "Simples";
            case COM_IMPOSTO -> "Com imposto";
            default -> "Desconhecido";
        };
    }

    private String gerarConteudoNota() {
        return "--- NOTA FISCAL ---\n" +
                "Cliente: " + nomeCliente + "\n" +
                "Valor: R$ " + valor + "\n" +
                "Tipo: " + obterDescricaoTipo() + "\n" +
                "---------------------";
    }
}

