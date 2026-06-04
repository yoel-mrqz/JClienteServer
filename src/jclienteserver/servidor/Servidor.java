package jclienteserver.servidor;

import java.io.*;
import java.net.*;
import java.util.Random;

// Clase principal del servidor
public class Servidor {

    private static final int PUERTO = 6000;

    public Servidor() {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor iniciado en el puerto " + PUERTO);

            // Esperamos la conexión del cliente
            System.out.println("Esperando al cliente...");
            Socket cliente = servidor.accept();
            System.out.println("Jugador cliente conectado.");

            // Creamos streams para la comunicación
            DataInputStream entrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

            boolean continuar = true;

            while (continuar) {
                System.out.println("Comenzando una nueva partida...");

                // Host elige un número aleatorio
                Random random = new Random();
                int numeroHost = random.nextInt(50) + 1;

                // Flujo principal del juego
                boolean numeroAdivinado = false;
                while (!numeroAdivinado) {
                    int intentoCliente = entrada.readInt();

                    // Comparamos los números
                    if (intentoCliente == numeroHost) {
                        salida.writeUTF("¡Felicidades! ¡Has adivinado el número!");
                        numeroAdivinado = true;
                    } else if (intentoCliente < numeroHost) {
                        salida.writeUTF("El número es mayor.");
                    } else {
                        salida.writeUTF("El número es menor.");
                    }
                }

                // Preguntar si el cliente desea jugar otra partida
                salida.writeUTF("¿Quieres jugar otra partida? (s/n)");
                String respuesta = entrada.readUTF().toLowerCase();

                if (!respuesta.equals("s")) {
                    continuar = false;
                    salida.writeUTF("Juego terminado. ¡Gracias por jugar!");
                }
            }

        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Servidor();
    }
}