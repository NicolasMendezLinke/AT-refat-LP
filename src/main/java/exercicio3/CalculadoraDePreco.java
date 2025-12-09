package exercicio3;

public class CalculadoraDePreco {

    public double calcularPreco(double precoBase, int tipoCliente, boolean feriado) {
        double desconto = calcularDescontoBase(tipoCliente);
        desconto += calcularDescontoPorFeriado(feriado);

        return aplicarDesconto(precoBase, desconto);
    }

    private double calcularDescontoBase(int tipoCliente) {
        final double DESCONTO_CLIENTE_PADRAO = 0.10;
        final double DESCONTO_CLIENTE_VIP = 0.15;

        return switch (tipoCliente) {
            case 1 -> DESCONTO_CLIENTE_PADRAO;
            case 2 -> DESCONTO_CLIENTE_VIP;
            default -> 0;
        };
    }

    private double calcularDescontoPorFeriado(boolean feriado) {
        final double DESCONTO_FERIADO = 0.05;
        return feriado ? DESCONTO_FERIADO : 0;
    }

    private double aplicarDesconto(double precoBase, double desconto) {
        return precoBase * (1 - desconto);
    }
}