package Client;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.*;


public class MainClient {
    public static void main(String[] args) {
        System.out.println("CLIENT!");

        try {
            int port = 3000;
            InetAddress serverAddress = InetAddress.getLocalHost();
            System.out.println("L'indirizzo del server è stato trovato ");
            DatagramSocket dSocket = new DatagramSocket();
            String message = "CIAO!"; //fare inserire il messaggio dall'utente
            DatagramPacket dpo = new DatagramPacket(
                    message.getBytes(),
                    message.length(),
                    serverAddress,
                    port);

            dSocket.send(dpo);

            byte [] bufferIn = new byte[256]; //fare array di byte
            DatagramPacket dpi = new DatagramPacket(bufferIn, bufferIn.length);

            dSocket.receive(dpi); //METODO BLOCCANTE

            String risposta = new String(dpi.getData(), 0, dpi.getLength());

            System.out.println("Ricezione affettuata " + risposta);




        } catch (UnknownHostException e) {
            System.err.println("Server non trovato o errore nella creazione");
        }

        catch (SocketException e) {
            System.err.println("Errore nell'accesso alla socket");
        }

        catch (IOException e) {
            System.err.println("Errore nell'invio o nella ricezione");
        }

    }
}

