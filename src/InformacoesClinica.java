
public class InformacoesClinica {

    public static String consultarProcedimentos() {
        return """
                PROCEDIMENTOS ODONTOLOGICOS

                1 - Limpeza dentaria
                2 - Aparelho ortodontico
                3 - Implantes dentarios
                4 - Protese dentaria
                5 - Facetas de resina
                """;
    }

    public static String consultarHorarios() {
        return """
                HORARIOS DE ATENDIMENTO

                Segunda a sexta: 08:00 as 18:00
                Sabado: 08:00 as 12:00
                Domingo: Fechado
                """;
    }

    public static String consultarPagamentos() {
        return """
                FORMAS DE PAGAMENTO

                - Pix
                - Cartao de credito
                - Cartao de debito
                """;
    }
}
