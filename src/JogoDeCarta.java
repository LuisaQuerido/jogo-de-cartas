import java.util.*;
class JogoDeCarta implements Jogo{

    @Override
    public  ArrayList <Jogador> iniciarJogo(){
        
        Scanner op = new Scanner (System.in);
	
        // Os jogadores irão escrever seus nomes
        Jogador j1 = new Jogador(op.nextLine());
        Jogador j2 = new Jogador (op.nextLine());
        Jogador j3 = new Jogador (op.nextLine());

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
        System.out.println("8 - Carta 9 - Os jogadores deverão colocar suas mãos em cima do baralho o mais rápido possivel. Quem for o último devrá comprar mais 3 cartas.");
        System.out.println("9 - No início de cada partida, os jogadores deverão escolher quais personagens irão assumir. Eles não podem escolher o mesmo personagem.");

        this.jogadores = jogadores;
        return jogadores;
    }

    public ArrayList <String> baralho = new ArrayList<>();

    {
        baralho.add("Amarelo 1");
        baralho.add("Amarelo 2");
        baralho.add("Amarelo 3");
        baralho.add("Amarelo 4");
        baralho.add("Amarelo 5");
        baralho.add("Amarelo 6");
        baralho.add("Amarelo 7");
        baralho.add("Amarelo 8");
        baralho.add("Amarelo 9");
         
        baralho.add("Amarelo 1");
        baralho.add("Amarelo 2");
        baralho.add("Amarelo 3");
        baralho.add("Amarelo 4");
        baralho.add("Amarelo 5");
        baralho.add("Amarelo 6");
        baralho.add("Amarelo 7");
        baralho.add("Amarelo 8");
        baralho.add("Amarelo 9");
        
        baralho.add("Amarelo 1");
        baralho.add("Amarelo 2");
        baralho.add("Amarelo 3");
        baralho.add("Amarelo 4");
        baralho.add("Amarelo 5");
        baralho.add("Amarelo 6");
        baralho.add("Amarelo 7");
        baralho.add("Amarelo 8");
        baralho.add("Amarelo 9");
        
        baralho.add("Azul 1");
        baralho.add("Azul 2");
        baralho.add("Azul 3");
        baralho.add("Azul 4");
        baralho.add("Azul 5");
        baralho.add("Azul 6");
        baralho.add("Azul 7");
        baralho.add("Azul 8");
        baralho.add("Azul 9");
         
        baralho.add("Azul 1");
        baralho.add("Azul 2");
        baralho.add("Azul 3");
        baralho.add("Azul 4");
        baralho.add("Azul 5");
        baralho.add("Azul 6");
        baralho.add("Azul 7");
        baralho.add("Azul 8");
        baralho.add("Azul 9");
         
        baralho.add("Azul 1");
        baralho.add("Azul 2");
        baralho.add("Azul 3");
        baralho.add("Azul 4");
        baralho.add("Azul 5");
        baralho.add("Azul 6");
        baralho.add("Azul 7");
        baralho.add("Azul 8");
        baralho.add("Azul 9");
         
        baralho.add("Verde 1");
        baralho.add("Verde 2");
        baralho.add("Verde 3");
        baralho.add("Verde 4");
        baralho.add("Verde 5");
        baralho.add("Verde 6");
        baralho.add("Verde 7");
        baralho.add("Verde 8");
        baralho.add("Verde 9");
        
        baralho.add("Verde 1");
        baralho.add("Verde 2");
        baralho.add("Verde 3");
        baralho.add("Verde 4");
        baralho.add("Verde 5");
        baralho.add("Verde 6");
        baralho.add("Verde 7");
        baralho.add("Verde 8");
        baralho.add("Verde 9");
        
        baralho.add("Verde 1");
        baralho.add("Verde 2");
        baralho.add("Verde 3");
        baralho.add("Verde 4");
        baralho.add("Verde 5");
        baralho.add("Verde 6");
        baralho.add("Verde 7");
        baralho.add("Verde 8");
        baralho.add("Verde 9");
        
        baralho.add("Vermelho 1");
        baralho.add("Vermelho 2");
        baralho.add("Vermelho 3");
        baralho.add("Vermelho 4");
        baralho.add("Vermelho 5");
        baralho.add("Vermelho 6");
        baralho.add("Vermelho 7");
        baralho.add("Vermelho 8");
        baralho.add("Vermelho 9");
        
        baralho.add("Vermelho 1");
        baralho.add("Vermelho 2");
        baralho.add("Vermelho 3");
        baralho.add("Vermelho 4");
        baralho.add("Vermelho 5");
        baralho.add("Vermelho 6");
        baralho.add("Vermelho 7");
        baralho.add("Vermelho 8");
        baralho.add("Vermelho 9");
        
        baralho.add("Vermelho 1");
        baralho.add("Vermelho 2");
        baralho.add("Vermelho 3");
        baralho.add("Vermelho 4");
        baralho.add("Vermelho 5");
        baralho.add("Vermelho 6");
        baralho.add("Vermelho 7");
        baralho.add("Vermelho 8");
        baralho.add("Vermelho 9");
        
    }
    
    
    public ArrayList <String> cartas_na_mesa = new ArrayList<>();

    {
        int indice = new java.util.Random().nextInt(baralho.size());
        cartas_na_mesa.add(baralho.get(indice));
        baralho.remove(indice);
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        String cartaAtual = cartas_na_mesa.get(cartas_na_mesa.size()-1);
        System.out.println("A carta atual é " + cartaAtual);
        jogador.aplicarEstrategia(cartaAtual, baralho, cartas_na_mesa);
    }

    private ArrayList<Jogador> jogadores = new ArrayList<>();

    @Override
    public boolean jogoAcabou() {
        if (jogadores == null || jogadores.isEmpty()) {
            return false;
        }

        int jogadoresAtivos = 0;

        for (Jogador j : jogadores) {
            int qtdCartas = j.cartas_mao.size();

            if (qtdCartas == 0) {
                System.out.println("Vitória! " + j.getNome() + " se livrou de todas as cartas!");
                return true;
            }

            if (qtdCartas < 25) {
                jogadoresAtivos++;
            }
        }

        if (jogadoresAtivos <= 1) {
            System.out.println("Fim de jogo! Todos os adversários foram eliminados.");
            return true;
        }

        return false;
    }
}