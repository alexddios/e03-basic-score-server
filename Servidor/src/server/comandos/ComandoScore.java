package server.comandos;

import model.HighScores;

/**
 * Mensaje 'score': añade una puntuación a la lista. No responde al cliente.
 * Recibe la línea completa ("score ana & 50 &") y es él quien le quita la palabra "score".
 */
public class ComandoScore implements Comando {
    private final HighScores hs;
    private final String linea;   // línea completa, con la palabra "score" delante

    public ComandoScore(HighScores hs, String linea) {
        this.hs = hs;
        this.linea = linea;
    }

    @Override
    public void ejecutar() {
        System.out.println("Processing 'score'");
        hs.addScore(linea.substring(5));   // de "score ana & 50 &" queda " ana & 50 &"
    }
}
