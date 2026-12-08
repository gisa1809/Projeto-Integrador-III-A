
import javax.net.ssl.*;
import java.io.*;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.setProperty("javax.net.ssl.trustStore", "cliente-truststore.p12");
        System.setProperty("javax.net.ssl.trustStorePassword", "Sorria123");
        System.setProperty("javax.net.ssl.trustStoreType", "PKCS12");

        try {
            SSLSocketFactory fabrica =
                    (SSLSocketFactory) SSLSocketFactory.getDefault();

            try (SSLSocket socket =
                         (SSLSocket) fabrica.createSocket("localhost", 5000);
                 BufferedReader entrada = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()));
                 PrintWriter saida = new PrintWriter(
                         socket.getOutputStream(), true)) {

                socket.startHandshake();

                System.out.println("Protocolo TLS: " +
                        socket.getSession().getProtocol());

                System.out.println("==================================");
                System.out.println("   SORRIA BEM ODONTOLOGICA");
                System.out.println("   CONEXAO SEGURA COM TLS");
                System.out.println("==================================");

                System.out.println("1 - Procedimentos odontologicos");
                System.out.println("2 - Horarios de atendimento");
                System.out.println("3 - Formas de pagamento");
                System.out.print("Escolha uma opcao: ");

                String opcao = teclado.nextLine();

                saida.println(opcao);

                String resposta;

                while ((resposta = entrada.readLine()) != null) {
                    System.out.println(resposta);
                }
            }

        } catch (Exception e) {
            System.out.println("Erro na conexao segura: " + e.getMessage());
            e.printStackTrace();
        }

        teclado.close();
    }
}
