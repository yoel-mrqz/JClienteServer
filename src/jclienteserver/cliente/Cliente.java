package jclienteserver.cliente;

import java.io.*;
import java.net.*;
import java.util.Scanner;

class Cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 6000;

    public Cliente() {
        try (Socket socket = new Socket(HOST, PUERTO);
             DataInputStream entrada = new DataInputStream(socket.getInputStream());
             DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Conectado al servidor. ¡Bienvenido al juego!");

            boolean continuar = true;

            while (continuar) {
                System.out.println("Nueva partida: ¡adivina el número entre 1 y 50!");

                boolean numeroAdivinado = false;
                while (!numeroAdivinado) {
                    System.out.print("Tu intento: ");
                    int intentoCliente = scanner.nextInt();

                    // Enviar el intento al servidor
                    salida.writeInt(intentoCliente);

                    // Leer la respuesta del servidor
                    String respuestaServidor = entrada.readUTF();
                    System.out.println(respuestaServidor);

                    // Si el cliente adivina el número, termina la partida
                    if (respuestaServidor.contains("¡Felicidades!")) {
                        numeroAdivinado = true;
                    }
                }

                // Preguntar si el cliente quiere jugar otra partida
                String mensajeServidor = entrada.readUTF();
                System.out.println(mensajeServidor);

                System.out.print("Tu respuesta (s/n): ");
                String respuesta = scanner.next().toLowerCase();
                salida.writeUTF(respuesta);

                if (!respuesta.equals("s")) {
                    continuar = false;
                    System.out.println("Juego terminado. ¡Gracias por jugar!");
                }
            }

        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Cliente();
    }
}
