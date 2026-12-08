import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner op = new Scanner (System.in);
        JogoDeCarta jc = new JogoDeCarta();

        System.out.println("\n================================ Bem-vindo ao KillerCards ================================");
        System.out.println("Digite o nome dos 3 jogadores:");

        ArrayList<Jogador> jogadores = jc.iniciarJogo();
        ArrayList<Integer> escolhidos = new ArrayList<>();

        for (int i = 0; i < jogadores.size(); i++) {
            String nomeAtual = jogadores.get(i).getNome();
            int escolha = -1;

            while (true) {
                System.out.print("\n" + nomeAtual + ", escolha seu personagem (0 = Dante, 1 = Iris, 2 = Cornélius): ");

                if (op.hasNextInt()) {
                    escolha = op.nextInt();
                    op.nextLine();

                    if (escolha >= 0 && escolha <= 2 && !escolhidos.contains(escolha)) {
                        break;
                    } else {
                        System.out.println("Opção inválida ou personagem já escolhido.");
                    }
                } else {
                    System.out.println("Entrada inválida! Digite apenas o número 0, 1 ou 2.");
                    op.nextLine();
                }
            }

            escolhidos.add(escolha);

            if (escolha == 0) {
                Personagem1 dante = new Personagem1(nomeAtual);
                dante.contarHistoria();
                jogadores.set(i, dante);

            } else if (escolha == 1) {
                Personagem2 iris = new Personagem2(nomeAtual);
                iris.contarHistoria();
                jogadores.set(i, iris);

            } else {
                Personagem3 cornelius = new Personagem3(nomeAtual);
                cornelius.contarHistoria();
                jogadores.set(i, cornelius);
            }

            jogadores.get(i).adicionarCartas_Mao(jc.baralho);
        }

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

            System.out.printf("\n%d Partida encerrada!", i + 1);
            System.out.printf("\nPlacar da %d Partida:", i + 1);

            for (Jogador j : jogadores) {
                System.out.printf("\n%s (%s) venceu %d partidas!\n", j.getNome(), j.getPersonagem(), j.getVitorias());
            }
        }
    }
}