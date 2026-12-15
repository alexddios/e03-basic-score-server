package server.comandos;

import model.HighScores;

import java.io.PrintWriter;

/** Mensaje 'get': responde al cliente con la lista de puntuaciones ("HIGH$$ nombre & puntos & ..."). */
public class ComandoGet implements Comando {
    private final HighScores hs;
    private final PrintWriter out;

    public ComandoGet(HighScores hs, PrintWriter out) {
        this.hs = hs;
        this.out = out;
    }

    @Override
    public void ejecutar() {
        System.out.println("Processing 'get'");
        out.println(hs.toString());
    }
}
