package server.comandos;

/**
 * Cualquier mensaje que no se reconoce: no hace nada salvo dejarlo en el log.
 * Existe para que la fábrica nunca devuelva null y el servidor no tenga que comprobarlo.
 */
public class ComandoIgnorar implements Comando {

    @Override
    public void ejecutar() {
        System.out.println("Ignoring input line");
    }
}
