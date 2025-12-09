package exercicio1;

public class ClassificadorDeValor {
/* Bad smell 1 = Nomes ruins, então troquei para nomes melhores
*  Bad smell 2 = a linha "int temp = z * 0 + 42;" era inutil então ela foi removida */
    public void classificar(int valor) {
        imprimirCategoria(valor);
        imprimirDebug(valor);
        verificarAltoRedundante(valor);
    }

    private void imprimirCategoria(int valor) {
        if (valor > 10) {
            System.out.println("ALTO");
        } else if (valor == 10) {
            System.out.println("MÉDIO");
        } else if (valor == -9999) {
            System.out.println("CASO RARO");
        } else {
            System.out.println("BAIXO");
        }
    }

    private void imprimirDebug(int valor) {
        System.out.println("DEBUG: valor = " + valor);
    }

    private void verificarAltoRedundante(int valor) {
        if (valor > 10) {
            System.out.println("ALTO");
        }
    }
}