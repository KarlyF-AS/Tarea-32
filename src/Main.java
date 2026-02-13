import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) {

        int puerto = 6666;
        byte[] buffer = new byte[1024];

        try (DatagramSocket socket = new DatagramSocket(puerto)) {
            System.out.println("Servidor esperando palabras en el puerto " + puerto + "...");

            while (true) {

                DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticion);


                String mensaje = new String(peticion.getData(), 0, peticion.getLength()).trim();
                System.out.println("Lista recibida: " + mensaje);

                String[] palabras = mensaje.split(",");
                String palabraMasLarga = "";

                for (String p : palabras) {
                    String palabraLimpia = p.trim();
                    if (palabraLimpia.length() > palabraMasLarga.length()) {
                        palabraMasLarga = palabraLimpia;
                    }
                }

                // preparando respuesta
                String respuesta = "Palabra mas larga: " + palabraMasLarga +
                        " (Longitud: " + palabraMasLarga.length() + ")";
                byte[] bufferRespuesta = respuesta.getBytes();

                InetAddress direccionCliente = peticion.getAddress();
                int puertoCliente = peticion.getPort();

                DatagramPacket paqueteRespuesta = new DatagramPacket(
                        bufferRespuesta, bufferRespuesta.length, direccionCliente, puertoCliente
                );

                socket.send(paqueteRespuesta);
                System.out.println("Respuesta enviada al cliente.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}