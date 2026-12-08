import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner op = new Scanner (System.in);
        JogoDeCarta jc = new JogoDeCarta();

        System.out.println("\n================================ Bem-vindo ao KillerCards ================================");
        System.out.println("Digite o nome dos 3 jogadores:");

        ArrayList<Jogador> jogadores = jc.iniciarJogo();

        int partidas;
        while (true) {
            System.out.print("\nQuantas partidas vocês querem jogar? ");
            if (op.hasNextInt()) {
                partidas = op.nextInt();
                op.nextLine();
                if (partidas > 0) {
                    break;
                } else {
                    System.out.println("Digite um número maior que 0.");
                }
            } else {
                System.out.println("Entrada inválida! Digite apenas um número inteiro.");
                op.nextLine();
            }
        }

        for (int i = 0; i < partidas; i++) {

            if (i > 0) {
                jc.reiniciarPartida();
            }

            System.out.printf("\n==================================== %d° Partida ====================================\n", i + 1);
            System.out.println("\n====== RESUMO INICIAL ======");
            for (Jogador j : jogadores) {
                System.out.println(j.getNome() + " (" + j.getPersonagem() + ") - Cartas na mão: " + j.getQuantidadeCartas() + " -> " + j.cartas_mao);
            }

            System.out.println("\n====== INÍCIO DOS TURNOS ======");
            int turno = 0;
            while (!jc.jogoAcabou()) {
                Jogador atual = jogadores.get(turno % jogadores.size());

                if (atual.cartas_mao.size() >= 25 && atual instanceof Personagem3) {
                    ((Personagem3) atual).usarSalvamento(jc.cartas_na_mesa);
                }

                if (atual.cartas_mao.size() >= 25) {
                    turno++;
                    continue;
                }

                System.out.println("\n-----------------------------------------------------------------------------------");
                System.out.println("Vez de: " + atual.getNome() + " | Total de cartas: " + atual.cartas_mao.size());

                if (atual instanceof Personagem2) {
                    ((Personagem2) atual).getDefesa();
                } else if (atual instanceof Personagem3) {
                    ((Personagem3) atual).getSalvamento();
                }

                jc.jogarTurno(atual);

                if (!jc.isJogarNovamente()) {
                    turno++;
                }
            }

            System.out.printf("\n%d° Partida encerrada!", i + 1);
            jc.pontuacao();
        }
    }
}