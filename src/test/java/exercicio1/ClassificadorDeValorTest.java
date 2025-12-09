package exercicio1;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClassificadorDeValorTest {

    private String capturarSaida(Runnable acao) {
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(saida));

        acao.run();

        System.setOut(original);
        return saida.toString();
    }

    @Test
    void deveImprimirAltoQuandoValorMaiorQue10() {
        ClassificadorDeValor classificador = new ClassificadorDeValor();

        String resultado = capturarSaida(() -> classificador.classificar(15));

        assertTrue(resultado.contains("ALTO"));
    }

    @Test
    void deveImprimirMedioQuandoValorIgualA10() {
        ClassificadorDeValor classificador = new ClassificadorDeValor();

        String resultado = capturarSaida(() -> classificador.classificar(10));

        assertTrue(resultado.contains("MÉDIO"));
    }

    @Test
    void deveImprimirBaixoQuandoValorMenorQue10() {
        ClassificadorDeValor classificador = new ClassificadorDeValor();

        String resultado = capturarSaida(() -> classificador.classificar(5));

        assertTrue(resultado.contains("BAIXO"));
    }
}