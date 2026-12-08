
import javax.net.ssl.*;
import java.io.*;

public class Servidor {

    public static void main(String[] args) {

        int porta = 5000;

        System.setProperty("javax.net.ssl.keyStore", "servidor.p12");
        System.setProperty("javax.net.ssl.keyStorePassword", "Sorria123");
        System.setProperty("javax.net.ssl.keyStoreType", "PKCS12");

        try {
            SSLServerSocketFactory fabrica =
                    (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();

            try (SSLServerSocket servidor =
                         (SSLServerSocket) fabrica.createServerSocket(porta)) {

                System.out.println("==================================");
                System.out.println("SERVIDOR SORRIA BEM COM TLS");
                System.out.println("Aguardando conexoes seguras...");
                System.out.println("==================================");

                while (true) {

                    try (SSLSocket cliente =
                                 (SSLSocket) servidor.accept();
                         BufferedReader entrada = new BufferedReader(
                                 new InputStreamReader(cliente.getInputStream()));
                         PrintWriter saida = new PrintWriter(
                                 cliente.getOutputStream(), true)) {

                        cliente.startHandshake();

                        System.out.println("Conexao TLS estabelecida!");

                        String opcao = entrada.readLine();
                        String resposta;

                        switch (opcao) {
                            case "1":
                                resposta = InformacoesClinica.consultarProcedimentos();
                                break;
                            case "2":
                                resposta = InformacoesClinica.consultarHorarios();
                                break;
                            case "3":
                                resposta = InformacoesClinica.consultarPagamentos();
                                break;
                            default:
                                resposta = "Opcao invalida.";
                        }

                        saida.println(resposta);
                        System.out.println("Consulta realizada: " + opcao);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
