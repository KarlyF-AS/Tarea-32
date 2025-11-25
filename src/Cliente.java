import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Cliente{

    public static void main(String[] args) {

        int puertoServidor = 6666;
        byte[] buffer = new byte[1024];

        try {
            InetAddress direccionServidor = InetAddress.getByName("localhost");

            // El sistema asigna un puerto libre automáticamente
            DatagramSocket socket = new DatagramSocket();

            // Lista de palabras a enviar
            String palabras = "hola,girasol,mañanitas,Buenos,dias";
            buffer = palabras.getBytes();

            // Paquete con los datos que enviamos al servidor
            DatagramPacket paqueteEnvio =
                    new DatagramPacket(buffer, buffer.length, direccionServidor, puertoServidor);

            socket.send(paqueteEnvio);
            System.out.println("Lista de palabras enviada al servidor.");

            // Preparamos un paquete para recibir la respuesta
            DatagramPacket paqueteRespuesta = new DatagramPacket(new byte[1024], 1024);

            // Esperamos la respuesta (bloqueante)
            socket.receive(paqueteRespuesta);

            // Convertimos el contenido del buffer
            String respuesta = new String(paqueteRespuesta.getData()).trim();
            System.out.println("Respuesta del servidor:");
            System.out.println(respuesta);

            socket.close();

        } catch (SocketException e) {
            e.printStackTrace();
        } catch (UnknownHostException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
}
