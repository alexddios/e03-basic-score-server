package server.comandos;

/**
 * Un mensaje del protocolo convertido en objeto (patrón Command).
 * Quien lo ejecuta (el servidor) no sabe si es un 'get', un 'score' o un mensaje que se ignora.
 */
public interface Comando {
    /** Hace lo que pide el mensaje. */
    void ejecutar();
}
