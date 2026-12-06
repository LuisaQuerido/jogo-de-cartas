import java.util.*;

class Jogador{
    Scanner op = new Scanner (System.in);
    
    ArrayList <String> personagens = new ArrayList<>();
	{
        personagens.add("Dante");
        personagens.add("Iris");
        personagens.add("Cornélius");
    }

    static ArrayList <String> personagens_escolhidos = new ArrayList<>();
   
    private String personagem;
    protected int quantidade_cartas;
    private String nome;

    private boolean usouHabilidadeCornelius = false;
    private int bloqueiosDesfeitosIris = 0;
    private boolean usouCartaSurpresa = false;

    // Metodo construtor
    public Jogador (String nome) {
        this.nome = nome;
    }

    public String pensarEstrategia(String cartaAtual) {

        if (!usouCartaSurpresa && !cartas_mao.isEmpty()) {
            System.out.println("Suas cartas: " + cartas_mao);
            System.out.println("Deseja usar sua Carta Surpresa para trocar 1 carta com o baralho? (S/N)");
            String resp = op.nextLine();
            if (resp.equalsIgnoreCase("S")) {
                usouCartaSurpresa = true;
                return "CARTA_SURPRESA";
            }
        }

        String[] cartas_na_mesa = cartaAtual.split(" ");
        boolean possuiCartaValida = false;

        for (int i = 0; i < cartas_mao.size(); i++) {
            String carta = cartas_mao.get(i);
            String[] verificar = cartas_mao.get(i).split(" ");

            if (verificar.length == 1 || cartas_na_mesa.length == 1 || cartas_na_mesa[0].equals(verificar[0]) ||
                (verificar.length > 1 && cartas_na_mesa.length > 1 && cartas_na_mesa[1].equals(verificar[1]))) {

                possuiCartaValida = true;
                break;
            }
        }

        if(!possuiCartaValida) {
            System.out.println("Você não possui cartas válidas.");
            return null;
        }

        while (true) {
            System.out.println("Suas cartas: " + cartas_mao);
            System.out.println("Qual carta você deseja jogar?");

            String escolha = op.nextLine();

            if (!cartas_mao.contains(escolha)) {
                System.out.println("Você não possui essa carta.");
                continue;
            }

            String[] carta_escolhida = escolha.split(" ");

            boolean mesmaCorOuNumero = (carta_escolhida.length > 1 && cartas_na_mesa.length > 1) &&
                    (cartas_na_mesa[0].equals(carta_escolhida[0]) || cartas_na_mesa[1].equals(carta_escolhida[1]));

            boolean ehEspecial = (carta_escolhida.length == 1 || cartas_na_mesa.length == 1);

            if (mesmaCorOuNumero || ehEspecial) {
                System.out.println("Carta válida!");
                return escolha;
            } else {
                System.out.println("Carta inválida. Escolha outra.");
            }
        }
    }

    public void aplicarEstrategia(String cartaAtual, ArrayList <String> baralho, ArrayList <String> cartas_na_mesa) {
        String escolha = pensarEstrategia(cartaAtual);

        if ("CARTA_SURPRESA".equals(escolha)) {
            System.out.println("Digite exatamente qual carta da sua mão deseja devolver ao baralho:");
            String cartaDevolver = op.nextLine();

            while (!cartas_mao.contains(cartaDevolver)) {
                System.out.println("Carta não encontrada na mão. Digite novamente:");
                cartaDevolver = op.nextLine();
            }

            cartas_mao.remove(cartaDevolver);
            baralho.add(cartaDevolver);

            int indice = new java.util.Random().nextInt(baralho.size());
            cartas_mao.add(baralho.get(indice));
            baralho.remove(indice);
            System.out.println("Carta trocada! Nova mão: " + cartas_mao);
            return;
        }

        if (escolha != null) {
            cartas_mao.remove(escolha);
            cartas_na_mesa.add(escolha);

        } else {
            if (!baralho.isEmpty()) {
                int indice = new java.util.Random().nextInt(baralho.size());
                cartas_mao.add(baralho.get(indice));
                baralho.remove(indice);
            }

            verificarVantagemCornelius(cartas_na_mesa);
        }
    }

    public void setPersonagem(int idPersonagem) {
        while (idPersonagem < 0 || idPersonagem >= personagens.size() ||
                personagens_escolhidos.contains(personagens.get(idPersonagem))) {

            System.out.println("Opção inválida ou personagem já escolhido. Digite 0 (Dante), 1 (Iris) ou 2 (Cornélius):");
            idPersonagem = op.nextInt();
            op.nextLine();
        }

        this.personagem = personagens.get(idPersonagem);
        personagens_escolhidos.add(personagem);
    }
    
    public String getPersonagem(){
        return personagem;
    }
    
    public String getNome()
    {
        return nome;
    }
    
    static public void NomesJogadores (Jogador a, Jogador b, Jogador c) {
        System.out.println("Nome = " + a);
        System.out.println("Nome = " + b.nome);
        System.out.println("Nome = " + c.nome);
    }

    @Override
    public String toString(){
        return this.nome;
    }

    ArrayList <String> cartas_mao = new ArrayList<>();

    public void adicionarCartas_Mao(ArrayList<String> baralho) {
        for (int i = 1; i <= 7; i++) {
            int indice = new java.util.Random().nextInt(baralho.size());
            cartas_mao.add(baralho.get(indice));
            baralho.remove(indice);
        }
        this.quantidade_cartas = cartas_mao.size();
    }

    // Vantagem do Cornélius: descarta 3 cartas ao atingir 25 ou mais (1x por partida)
    public void verificarVantagemCornelius(ArrayList<String> cartas_na_mesa) {
        if ("Cornélius".equals(this.personagem) && !usouHabilidadeCornelius && cartas_mao.size() >= 25) {
            usouHabilidadeCornelius = true;
            System.out.println(nome + " (Cornélius) atingiu " + cartas_mao.size() + " cartas e ativou sua habilidade! Descartando 3 cartas...");

            for (int i = 0; i < 3 && !cartas_mao.isEmpty(); i++) {
                String descartada = cartas_mao.remove(cartas_mao.size() - 1);
                cartas_na_mesa.add(descartada);
            }
        }
    }

    // Vantagem da Íris: pode desfazer até 2 bloqueios na partida
    public boolean tentarDesfazerBloqueio() {
        if ("Iris".equals(this.personagem) && bloqueiosDesfeitosIris < 2) {
            System.out.println(nome + " (Íris), deseja usar sua habilidade para desfazer o bloqueio? (Restam " + (2 - bloqueiosDesfeitosIris) + ") [S/N]");
            String resp = op.nextLine();
            if (resp.equalsIgnoreCase("S")) {
                bloqueiosDesfeitosIris++;
                return true;
            }
        }
        return false;
    }

    public int getQuantidadeCartas() {
        return cartas_mao.size();
    }
}
