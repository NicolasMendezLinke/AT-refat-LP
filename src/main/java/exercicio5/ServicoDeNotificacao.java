package exercicio5;

public class ServicoDeNotificacao {

    private final Notificador notificador;

    public ServicoDeNotificacao(Notificador notificador) {
        this.notificador = notificador;
    }

    public void notificar(String mensagem) {
        notificador.enviar(mensagem);
    }
}
