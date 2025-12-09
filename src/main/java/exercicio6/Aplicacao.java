package exercicio6;

public class Aplicacao {

    public static void main(String[] args) {

        Documento pdf = new PdfDocumento();
        Documento html = new HtmlDocumento();
        Documento desconhecido = new DocumentoDesconhecido();

        pdf.imprimir();
        html.imprimir();
        desconhecido.imprimir();
    }
}

