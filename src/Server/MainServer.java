package Server;

import java.io.IOException;
import java.net.*;


public class MainServer {
    public static void main(String[] args) {
        System.out.println("SERVER!");
        try {
            DatagramSocket dSocket = new DatagramSocket(3000);
            byte[] bufferIn = new byte[256]; //fare array di byte
            DatagramPacket dpi = new DatagramPacket(bufferIn, bufferIn.length);

            dSocket.receive(dpi); //METODO BLOCCANTE
            System.out.println("Ricezione affettuata");
            //ECHO
            String message = new String(dpi.getData(), 0, dpi.getLength());

            InetAddress clientAddress = dpi.getAddress();
            int port = dpi.getPort();
            DatagramPacket outp = new DatagramPacket(
                    message.getBytes(),
                    message.length(),
                    clientAddress,
                    port);
            dSocket.send(outp);

            //chiudo il socket? no perché un altro client non si può connettere


        } catch (BindException e) {
            System.err.println("Porta già in uso");
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            System.err.println("Errore nell'uso delle periferiche");
        }

    }
}
