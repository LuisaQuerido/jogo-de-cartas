import java.util.*;
class JogoDeCarta implements Jogo{

    public ArrayList <String> baralho = new ArrayList<>();
    public ArrayList <String> cartas_na_mesa = new ArrayList<>();
    private final ArrayList<Jogador> jogadores = new ArrayList<>();

    private boolean jogarNovamente = false;
    private final Scanner scannerJogo = new Scanner(System.in);

    @Override
    public ArrayList <Jogador> iniciarJogo(){

        // Os jogadores irão escrever seus nomes
        Scanner op = new Scanner (System.in);
        String[] nomes = new String[3];

        for (int i = 0; i < 3; i++) {
            nomes[i] = op.nextLine();
        }

        System.out.println("\nSejam bem-vindos ao KillerCards. A seguir serão apresentadas as regras do jogo.");
        System.out.println("Regras principais:");
        System.out.println("1 - O número máximo de cartas que um jogador pode ter na mão é 24. Caso esse limite seja ultrapassado, o jogador será eliminado.");
        System.out.println("2 - Carta 7: exige que um jogador troque sua mão com a de outro jogador de sua escolha.");
        System.out.println("3 - Carta 0: todos os jogadores deverão trocar suas cartas na ordem em que foram cadastrados.");
        System.out.println("4 - Discard All: permite que o jogador descarte todas as cartas da mesma cor de uma só vez, onde a última carta descartada será a carta da mesa.");
        System.out.println("5 - Wild Color Roullete: o jogador que utilizar essa carta deverá escolher uma cor e próximo jogador deverá comprar cartas da pilha de compras até obter uma carta da cor escolhida.");
        System.out.println("6 - Skip Everyone: carta que permite que o jogador bloqueie todos os outros jogadores e jogue novamente.");
        System.out.println("7 - Cartas +6 e +10: exige que o próximo jogador compre 6 ou 10 cartas de umá so vez.");
        System.out.println("8 - Carta 9: O jogador que jogar essa carta obriga um de seus adversários a comprar 3 cartas, onde essa escolha é feita aleatoriamente.");
        System.out.println("9 - No início de cada partida, os jogadores deverão escolher quais personagens irão assumir. Eles não podem escolher o mesmo personagem.");

        ArrayList<Integer> escolhidos = new ArrayList<>();

        for (int i = 0; i < nomes.length; i++) {
            String nomeAtual = nomes[i];
            int escolha;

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
            Jogador novoJogador;

            if (escolha == 0) {
                novoJogador = new Personagem1(nomeAtual);
                novoJogador.modificaRegra(cartas_na_mesa);
            } else if (escolha == 1) {
                novoJogador = new Personagem2(nomeAtual);
            } else {
                novoJogador = new Personagem3(nomeAtual);
            }

            novoJogador.contarHistoria();
            novoJogador.adicionarCartas_Mao(baralho);
            jogadores.add(novoJogador);
        }

        return jogadores;
    }

    {
        String[] cores = {"Amarelo", "Azul", "Verde", "Vermelho"};
        for (String cor : cores) {
            // Carta 0
            baralho.add(cor + " 0");
            baralho.add(cor + " 0");
            baralho.add(cor + " 0");

            // Carta 1
            baralho.add(cor + " 1");
            baralho.add(cor + " 1");
            baralho.add(cor + " 1");

            // Carta 2
            baralho.add(cor + " 2");
            baralho.add(cor + " 2");
            baralho.add(cor + " 2");

            // Carta 3
            baralho.add(cor + " 3");
            baralho.add(cor + " 3");
            baralho.add(cor + " 3");

            // Carta 4
            baralho.add(cor + " 4");
            baralho.add(cor + " 4");
            baralho.add(cor + " 4");

            // Carta 5
            baralho.add(cor + " 5");
            baralho.add(cor + " 5");
            baralho.add(cor + " 5");

            // Carta 6
            baralho.add(cor + " 6");
            baralho.add(cor + " 6");
            baralho.add(cor + " 6");

            // Carta 7
            baralho.add(cor + " 7");
            baralho.add(cor + " 7");
            baralho.add(cor + " 7");

            // Carta 8
            baralho.add(cor + " 8");
            baralho.add(cor + " 8");
            baralho.add(cor + " 8");

            // Carta 9
            baralho.add(cor + " 9");
            baralho.add(cor + " 9");
            baralho.add(cor + " 9");

            // Carta +6
            baralho.add(cor + " +6");
            baralho.add(cor + " +6");
            baralho.add(cor + " +6");

            // Carta DiscardAll
            baralho.add(cor + " DiscardAll");
            baralho.add(cor + " DiscardAll");
            baralho.add(cor + " DiscardAll");

            // Carta SkipEveryone
            baralho.add(cor + " SkipEveryone");
            baralho.add(cor + " SkipEveryone");
            baralho.add(cor + " SkipEveryone");
        }

        // Cartas Coringa (sem cor)
        for (int i = 0; i < 4; i++) {
            baralho.add("Coringa WildColorRoulette");
            baralho.add("Coringa +10");
        }
        
    }

    {
        int indice;
        String cartaSorteada;
        String[] partes;

        do {
            indice = new java.util.Random().nextInt(baralho.size());
            cartaSorteada = baralho.get(indice);
            partes = cartaSorteada.split(" ");
        } while (partes[0].equals("Coringa") || partes[1].length() != 1 || partes[1].equals("0") ||
                partes[1].equals("7") || partes[1].equals("9"));

        cartas_na_mesa.add(cartaSorteada);
        baralho.remove(indice);
    }

    public boolean isJogarNovamente() {
        return jogarNovamente;
    }

    public static void atualizarBaralhoComDescarte(ArrayList<String> baralho, ArrayList<String> cartas_na_mesa) {
        if (cartas_na_mesa.size() > 1) {
            String novaCartaTopo = cartas_na_mesa.remove(cartas_na_mesa.size() - 1);

            for (String cartaAntiga : cartas_na_mesa) {
                // Restaura o nome original de Coringa caso tenha tido cor definida na mesa
                if (cartaAntiga.endsWith(" +10")) {
                    baralho.add("Coringa +10");
                } else if (cartaAntiga.endsWith(" WildColorRoulette")) {
                    baralho.add("Coringa WildColorRoulette");
                } else {
                    baralho.add(cartaAntiga);
                }
            }

            cartas_na_mesa.clear();
            cartas_na_mesa.add(novaCartaTopo);

            Collections.shuffle(baralho);
            System.out.println("A carta anterior voltou ao baralho e a pilha foi reembaralhada!");
        }
    }

    private void comprarCartas(Jogador alvo, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            if (!baralho.isEmpty()) {
                int idx = Jogo.criarNumeroAleatorio(baralho.size());
                alvo.cartas_mao.add(baralho.remove(idx));
            }
        }
        alvo.quantidade_cartas = alvo.cartas_mao.size();

        if (alvo.cartas_mao.size() >= 25 && alvo instanceof Personagem3) {
            alvo.modificaRegra(cartas_na_mesa);
            atualizarBaralhoComDescarte(baralho, cartas_na_mesa);
        }
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        jogarNovamente = false;
        int tamanhoMesaAntes = cartas_na_mesa.size();

        String cartaAtual = cartas_na_mesa.get(cartas_na_mesa.size() - 1);
        System.out.println("A carta atual é: " + cartaAtual + ".");
        jogador.aplicarEstrategia(cartaAtual, baralho, cartas_na_mesa);

        if (cartas_na_mesa.size() > tamanhoMesaAntes) {
            String cartaJogada = cartas_na_mesa.get(cartas_na_mesa.size() - 1);

            aplicarEfeitoCartaEspecial(jogador, cartaJogada);

            atualizarBaralhoComDescarte(baralho, cartas_na_mesa);
        }
    }

    public static void reembaralharSeNecessario(ArrayList<String> baralho, ArrayList<String> cartas_na_mesa) {
        if (baralho.isEmpty() && cartas_na_mesa.size() > 1) {
            String topo = cartas_na_mesa.remove(cartas_na_mesa.size() - 1);
            baralho.addAll(cartas_na_mesa);
            cartas_na_mesa.clear();
            cartas_na_mesa.add(topo);
            Collections.shuffle(baralho);
            System.out.println("Baralho reembaralhado a partir das cartas da mesa!");
        }
    }

    public void aplicarEfeitoCartaEspecial(Jogador atual, String cartaJogada) {
        String[] partes = cartaJogada.split(" ");
        String cor = partes[0];
        String valor = partes.length > 1 ? partes[1] : "";

        int idxAtual = jogadores.indexOf(atual);
        Jogador proximo = null;

        for (int step = 1; step <= jogadores.size(); step++) {
            Jogador candidato = jogadores.get((idxAtual + step) % jogadores.size());

            if (candidato.cartas_mao.size() < 25 && candidato != atual) {
                proximo = candidato;
                break;
            }
        }

        switch (valor) {
            case "7": // O jogador escolhe trocar a mão com outro jogador.
                System.out.println("Efeito Carta 7! Escolha o número do jogador para trocar de mão:");
                ArrayList<Jogador> alvos7 = new ArrayList<>();

                for (Jogador j : jogadores) {
                    if (j != atual && j.cartas_mao.size() < 25) {
                        alvos7.add(j);
                        System.out.println((alvos7.size() - 1) + " - " + j.getNome() + " (" + j.cartas_mao.size() + " cartas)");
                    }
                }

                if (!alvos7.isEmpty()) {
                    int esc;
                    while (true) {
                        if (scannerJogo.hasNextInt()) {
                            esc = scannerJogo.nextInt();
                            scannerJogo.nextLine();
                            if (esc >= 0 && esc < alvos7.size()) {
                                break;
                            }
                        } else {
                            scannerJogo.nextLine();
                        }
                        System.out.println("Opção inválida. Digite apenas o número correspondente:");
                    }

                    Jogador escolhido = alvos7.get(esc);
                    ArrayList<String> temp = new ArrayList<>(atual.cartas_mao);

                    atual.cartas_mao.clear();
                    atual.cartas_mao.addAll(escolhido.cartas_mao);

                    escolhido.cartas_mao.clear();
                    escolhido.cartas_mao.addAll(temp);

                    atual.quantidade_cartas = atual.cartas_mao.size();
                    escolhido.quantidade_cartas = escolhido.cartas_mao.size();

                    System.out.println(atual.getNome() + " trocou de mão com " + escolhido.getNome() + "!");
                }
                break;

            case "0": // Rotaciona as mãos entre todos os jogadores ativos.
                System.out.println("Efeito Carta 0! Todos os jogadores trocaram suas mãos!");
                ArrayList<Jogador> ativos = new ArrayList<>();

                for (Jogador j : jogadores) {
                    if (j.cartas_mao.size() < 25) ativos.add(j);
                }

                if (ativos.size() > 1) {
                    ArrayList<String> maoUltimo = new ArrayList<>(ativos.get(ativos.size() - 1).cartas_mao);

                    for (int i = ativos.size() - 1; i > 0; i--) {
                        ativos.get(i).cartas_mao.clear();
                        ativos.get(i).cartas_mao.addAll(ativos.get(i - 1).cartas_mao);
                    }

                    ativos.get(0).cartas_mao.clear();
                    ativos.get(0).cartas_mao.addAll(maoUltimo);

                    for (Jogador j : ativos) {
                        j.quantidade_cartas = j.cartas_mao.size();
                    }
                }
                break;

            case "DiscardAll": // Descarta todas as cartas da mesma cor da mão do jogador.
                int descartadas = 0;
                Iterator<String> it = atual.cartas_mao.iterator();

                while (it.hasNext()) {
                    String c = it.next();
                    if (c.startsWith(cor + " ")) {
                        it.remove();
                        cartas_na_mesa.add(c);
                        descartadas++;
                    }
                }

                atual.quantidade_cartas = atual.cartas_mao.size();
                System.out.println("Efeito Discard All! " + atual.getNome() + " descartou mais " + descartadas + " carta(s) da cor " + cor + ".");
                break;

            case "WildColorRoulette": // Escolhe uma cor e o próximo compra até tirar uma carta dessa cor.
                System.out.println("Efeito Wild Color Roulette! Escolha uma cor (Amarelo, Azul, Verde, Vermelho):");
                String corEscolhida = scannerJogo.nextLine().trim();

                while (!corEscolhida.equalsIgnoreCase("Amarelo") && !corEscolhida.equalsIgnoreCase("Azul") &&
                        !corEscolhida.equalsIgnoreCase("Verde") && !corEscolhida.equalsIgnoreCase("Vermelho")) {
                    System.out.println("Cor inválida. Digite Amarelo, Azul, Verde ou Vermelho:");
                    corEscolhida = scannerJogo.nextLine().trim();
                }

                corEscolhida = corEscolhida.substring(0, 1).toUpperCase() + corEscolhida.substring(1).toLowerCase();
                cartas_na_mesa.set(cartas_na_mesa.size() - 1, corEscolhida + " WildColorRoulette");

                if (proximo != null) {
                    System.out.println(proximo.getNome() + " vai comprar cartas até sair " + corEscolhida + "...");
                    int compradas = 0;

                    while (true) {
                        reembaralharSeNecessario(baralho, cartas_na_mesa);
                        if (baralho.isEmpty()) break;
                        String puxada = baralho.remove(Jogo.criarNumeroAleatorio(baralho.size()));
                        proximo.cartas_mao.add(puxada);
                        compradas++;

                        if (puxada.startsWith(corEscolhida + " ")) {
                            break;
                        }
                    }

                    proximo.quantidade_cartas = proximo.cartas_mao.size();
                    System.out.println(proximo.getNome() + " comprou " + compradas + " carta(s)!");

                    if (proximo.cartas_mao.size() >= 25 && proximo instanceof Personagem3) {
                        proximo.modificaRegra(cartas_na_mesa);
                    }
                }
                break;

            case "SkipEveryone": // Bloqueia todos e permite jogar novamente (Íris pode tentar defender).
                System.out.println("Efeito Skip Everyone! " + atual.getNome() + " (" + atual.getPersonagem() + ")" + " bloqueou todos os jogadores!");
                boolean alguemDefendeu = false;

                for (Jogador j : jogadores) {
                    if (j != atual && j.cartas_mao.size() < 25 && j instanceof Personagem2) {
                        if (j.modificaRegra(cartas_na_mesa)) {
                            alguemDefendeu = true;
                            break;
                        }
                    }
                }

                if (!alguemDefendeu) {
                    jogarNovamente = true;
                    System.out.println(atual.getNome() + " jogará novamente!");
                }
                break;

            case "+6": // Adiciona +6 cartas no próximo jogador.
                if (proximo != null) {
                    System.out.println("Efeito +6! " + proximo.getNome() + " (" + proximo.getPersonagem() + ")" + " comprou 6 cartas!");
                    comprarCartas(proximo, 6);
                }
                break;

            case "+10": // O jogador escolhe a cor do Coringa +10 e aplica +10 no próximo jogador.
                System.out.println("Escolha a nova cor para o +10 (Amarelo, Azul, Verde, Vermelho):");
                String corMais10 = scannerJogo.nextLine().trim();

                while (!corMais10.equalsIgnoreCase("Amarelo") && !corMais10.equalsIgnoreCase("Azul") &&
                        !corMais10.equalsIgnoreCase("Verde") && !corMais10.equalsIgnoreCase("Vermelho")) {
                    System.out.println("Entrada inválida. Digite Amarelo, Azul, Verde ou Vermelho:");
                    corMais10 = scannerJogo.nextLine().trim();
                }

                corMais10 = corMais10.substring(0, 1).toUpperCase() + corMais10.substring(1).toLowerCase();
                cartas_na_mesa.set(cartas_na_mesa.size() - 1, corMais10 + " +10");

                if (proximo != null) {
                    System.out.println("Efeito +10! " + proximo.getNome() + " (" + proximo.getPersonagem() + ")" + " comprou 10 cartas!");
                    comprarCartas(proximo, 10);
                }
                break;

            case "9": // Sorteia aleatoriamente um adversário ativo para comprar 3 cartas.
                ArrayList<Jogador> candidatos9 = new ArrayList<>();

                for (Jogador j : jogadores) {
                    if (j != atual && j.cartas_mao.size() < 25) {
                        candidatos9.add(j);
                    }
                }

                if (!candidatos9.isEmpty()) {
                    Jogador sorteado = candidatos9.get(Jogo.criarNumeroAleatorio(candidatos9.size()));
                    String msg = "Jogador Sorteado: " + sorteado.getNome() + " (" + sorteado.getPersonagem() + "). Compre 3 cartas.";
                    System.out.println(msg);
                    comprarCartas(sorteado, 3);
                }
                break;
        }
    }

    public void reiniciarPartida() {
        for (Jogador j : jogadores) {
            baralho.addAll(j.cartas_mao);
            j.cartas_mao.clear();
            j.quantidade_cartas = 0;
        }

        for (String cartaMesa : cartas_na_mesa) {
            if (cartaMesa.endsWith(" +10")) {
                baralho.add("Coringa +10");
            } else if (cartaMesa.endsWith(" WildColorRoulette")) {
                baralho.add("Coringa WildColorRoulette");
            } else {
                baralho.add(cartaMesa);
            }
        }

        cartas_na_mesa.clear();
        Collections.shuffle(baralho);

        int indice;
        String cartaSorteada;
        String[] partes;

        do {
            indice = new java.util.Random().nextInt(baralho.size());
            cartaSorteada = baralho.get(indice);
            partes = cartaSorteada.split(" ");
        } while (partes[0].equals("Coringa") || partes[1].length() != 1 || partes[1].equals("0") ||
                partes[1].equals("7") || partes[1].equals("9"));

        cartas_na_mesa.add(cartaSorteada);
        baralho.remove(indice);

        for (Jogador j : jogadores) {
            j.adicionarCartas_Mao(baralho);
            j.resetarHabilidade();
        }
    }

    @Override
    public boolean jogoAcabou() {
        if (jogadores == null || jogadores.isEmpty()) {
            return false;
        }

        int jogadoresAtivos = 0;
        Jogador ultimoAtivo = null;

        for (Jogador j : jogadores) {
            int qtdCartas = j.cartas_mao.size();

            if (qtdCartas == 0) {
                System.out.println("Vitória! " + j.getNome() + " (" + j.getPersonagem() + ") se livrou de todas as cartas!");
                j.vitorias += 1;
                return true;
            }

            if (qtdCartas < 25) {
                jogadoresAtivos++;
                ultimoAtivo = j;
            }
        }

        if (jogadoresAtivos <= 1 && ultimoAtivo != null) {
            System.out.println("Fim de jogo!" + ultimoAtivo.getNome() + " (" + ultimoAtivo.getPersonagem() + ") venceu todos os adversários foram eliminados.");
            ultimoAtivo.vitorias += 1;
            return true;
        }

        return false;
    }

    public void pontuacao() {
        System.out.println("\n====== PLACAR GERAL ======");
        Jogador vencedor = jogadores.get(0);
        boolean empate = false;

        for (Jogador j : jogadores) {
            System.out.println(j.getNome() + " (" + j.getPersonagem() + "): " + j.getVitorias() + " vitória(s)");
            if (j != vencedor) {
                if (j.getVitorias() > vencedor.getVitorias()) {
                    vencedor = j;
                    empate = false;
                } else if (j.getVitorias() == vencedor.getVitorias()) {
                    empate = true;
                }
            }
        }

        if (empate) {
            System.out.println("Resultado: O jogo está empatado!");
        } else {
            System.out.println("Vencedor: " + vencedor.getNome() + " (" + vencedor.getPersonagem() + ")!");
        }
    }
}