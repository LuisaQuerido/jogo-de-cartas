import java.util.ArrayList;

public interface Jogo {
    public ArrayList<Jogador> iniciarJogo();

    public void jogarTurno(Jogador jogador);

    public boolean jogoAcabou();

    public static int criarNumeroAleatorio(int limite) {
        return new java.util.Random().nextInt(limite);
    }
}
