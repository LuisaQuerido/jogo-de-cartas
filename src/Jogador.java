import java.util.*;

public abstract class Jogador{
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
    private final String nome;
    protected int vitorias;

    /// Metodo construtor
    public Jogador (String nome) {
        this.nome = nome;
    }

    public String pensarEstrategia(String cartaAtual) {
        System.out.println("Suas cartas: " + cartas_mao);

        String resp;
        while (true) {
            System.out.print("Deseja comprar 1 carta do baralho em vez de jogar? (S/N) ");
            resp = op.nextLine().trim();

            if (resp.equalsIgnoreCase("S") || resp.equalsIgnoreCase("N")) {
                break;
            }
            System.out.println("Opção inválida! Por favor, digite apenas S ou N.");
        }

        if (resp.equalsIgnoreCase("S")) {
            return "COMPRAR";
        }

        String[] cartas_na_mesa = cartaAtual.split(" ");
        boolean possuiCartaValida = false;

        for (int i = 0; i < cartas_mao.size(); i++) {
            String[] verificar = cartas_mao.get(i).split(" ");

            boolean ehCoringa = verificar[0].equals("Coringa") || cartas_na_mesa[0].equals("Coringa");
            boolean mesmaCorOuValor = cartas_na_mesa[0].equals(verificar[0]) ||
                    (verificar.length > 1 && cartas_na_mesa.length > 1 && cartas_na_mesa[1].equals(verificar[1]));

            if (ehCoringa || mesmaCorOuValor) {
                possuiCartaValida = true;
                break;
            }
        }

        if (!possuiCartaValida) {
            System.out.println("Você escolheu não comprar, mas não possui cartas válidas. Passando a vez...");
            return "PASSAR";
        }

        while (true) {
            System.out.print("Qual carta você deseja jogar? ");
            String escolha = op.nextLine().trim();

            if (!cartas_mao.contains(escolha)) {
                System.out.println("Você não possui essa carta.");
                continue;
            }

            String[] carta_escolhida = escolha.split(" ");

            boolean ehCoringa = carta_escolhida[0].equals("Coringa") || cartas_na_mesa[0].equals("Coringa");
            boolean mesmaCorOuNumero = (carta_escolhida.length > 1 && cartas_na_mesa.length > 1) &&
                    (cartas_na_mesa[0].equals(carta_escolhida[0]) || cartas_na_mesa[1].equals(carta_escolhida[1]));

            if (ehCoringa || mesmaCorOuNumero) {
                System.out.println("Carta válida!");
                return escolha;
            } else {
                System.out.println("Carta inválida. Escolha outra.");
            }
        }
    }

    public void aplicarEstrategia(String cartaAtual, ArrayList<String> baralho, ArrayList<String> cartas_na_mesa) {
        String escolha = pensarEstrategia(cartaAtual);

        if ("PASSAR".equals(escolha)) {
            return;
        }

        if ("COMPRAR".equals(escolha)) {
            JogoDeCarta.reembaralharSeNecessario(baralho, cartas_na_mesa);

            if (!baralho.isEmpty()) {
                int indice = new java.util.Random().nextInt(baralho.size());
                String comprada = baralho.remove(indice);
                cartas_mao.add(comprada);
                this.quantidade_cartas = cartas_mao.size();
                System.out.println("Você comprou: " + comprada);
            }

            if (cartas_mao.size() >= 25 && this instanceof Personagem3) {
                this.modificaRegra(cartas_na_mesa);
                JogoDeCarta.atualizarBaralhoComDescarte(baralho, cartas_na_mesa);
            }
        } else {
            cartas_mao.remove(escolha);
            cartas_na_mesa.add(escolha);
            this.quantidade_cartas = cartas_mao.size();
        }
    }

    public void setPersonagem(int idPersonagem) {
        while (idPersonagem < 0 || idPersonagem >= personagens.size() ||
                personagens_escolhidos.contains(personagens.get(idPersonagem))) {

            System.out.println("Opção inválida ou personagem já escolhido.");
            System.out.print("Digite 0 (Dante), 1 (Iris) ou 2 (Cornélius): ");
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

    public int getVitorias() {
        return vitorias;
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

    public int getQuantidadeCartas() {
        return cartas_mao.size();
    }

    public void resetarHabilidade() {}

    public abstract void contarHistoria();
    public abstract boolean modificaRegra(ArrayList<String> cartas_na_mesa);
}
