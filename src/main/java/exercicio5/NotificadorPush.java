package exercicio5;

public class NotificadorPush implements Notificador {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando PUSH: " + mensagem);
    }
}

