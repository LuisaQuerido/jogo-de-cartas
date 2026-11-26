import java.util.ArrayList;
import java.util.Scanner;

public class JogoDeCarta implements Jogo{

    @Override
    public  ArrayList <Jogador> iniciarJogo(){

        Scanner op = new Scanner (System.in);

        // Os jogadores irão escrever seus nomes
        Jogador j1 = new Jogador(op.nextLine());
        Jogador j2 = new Jogador(op.nextLine());
        Jogador j3 = new Jogador(op.nextLine());

        ArrayList <Jogador> jogadores = new ArrayList<>();

        jogadores.add(j1);
        jogadores.add(j2);
        jogadores.add(j3);

        System.out.println("Sejam bem-vindos ao KillerCards. A seguir serão apresentadas as regras do jogo.");
        System.out.println("Regras principais:");
        System.out.println("1 - O número máximo de cartas que um jogador pode ter na mão é 24. Caso esse limite seja ultrapassado, o jogador será eliminado.");
        System.out.println("2 - Carta 7: exige que um jogador troque sua mão com a de outro jogador e que todos fiquem em silêncio. Quem falar deverá comprar 3 cartas.");
        System.out.println("3 - Carta 0: todos os jogadores deverão trocar suas cartas.");
        System.out.println("4 - Discard All: permite que o jogador descarte todas as cartas da mesma cor de uma só vez.");
        System.out.println("5 - Wild Color Roullete: o jogador que utilizar essa carta deverá escolher uma cor e próximo jogador deverá comprar cartas da pilha de compras até obter uma carta da cor escolhida.");
        System.out.println("6 - Skip Everyone: carta que permite que o jogador bloqueie todo mundo e jogue novamente.");
        System.out.println("7 - Cartas +6 e +10: exige que os jogadores comprem 6 ou 10 cartas de umá so vez.");
        System.out.println("8 - Carta 9 - Os jogadores deverão colocar suas mãos em cima do baralho o mais rápido possível. Quem for o último devrá comprar mais 3 cartas.");
        System.out.println("9 - No início de cada partida, os jogadores deverão escolher quais personagens irão assumir. Eles não podem escolher o mesmo personagem.");
        System.out.println("Os jogadores participantes são:");

        return jogadores;
    }

    @Override
    public void jogarTurno(Jogador jogador) {

    }

    @Override
    public boolean jogoAcabou(){
        return true;
    }

}