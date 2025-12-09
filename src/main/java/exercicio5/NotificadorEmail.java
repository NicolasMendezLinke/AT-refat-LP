package exercicio5;

public class NotificadorEmail implements Notificador {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando EMAIL: " + mensagem);
    }
}

