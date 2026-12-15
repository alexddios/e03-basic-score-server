package server.comandos;

import model.HighScores;

import java.io.PrintWriter;

/**
 * Convierte la línea que llega por el socket en el Comando que le corresponde.
 * Es el único sitio que conoce el formato de los mensajes: para añadir uno nuevo
 * al protocolo, se crea su clase y se añade una condición aquí.
 */
public class FabricaComandos {
    /**
     * @param linea mensaje recibido del cliente
     * @param hs    lista de puntuaciones sobre la que trabajan los comandos
     * @param out   canal para responder al cliente (lo usa 'get')
     * @return 'get' → ComandoGet; empieza por 'score' → ComandoScore; otra cosa → ComandoIgnorar (nunca null)
     */
    public static Comando crear(String linea, HighScores hs, PrintWriter out){
        if (linea.trim().toLowerCase().equals("get")) {
            return new ComandoGet(hs,out);
        } else if ((linea.length() >= 6) && // "score"
                (linea.substring(0, 5).toLowerCase().equals("score"))) {
            return new ComandoScore(hs,linea);
        } else
            return new ComandoIgnorar();
    }
}
