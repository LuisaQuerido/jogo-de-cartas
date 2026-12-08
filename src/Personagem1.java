import java.util.ArrayList;

public final class Personagem1 extends Jogador {

    public Personagem1 (String nome) {
        super(nome);
        setPersonagem(0);
    }

    @Override
    public void adicionarCartas_Mao(ArrayList<String> baralho) {
        for (int i = 1; i <= 5; i++) {
            int indice = new java.util.Random().nextInt(baralho.size());
            cartas_mao.add(baralho.get(indice));
            baralho.remove(indice);
        }
        this.quantidade_cartas = cartas_mao.size();
    }

    public void modificaRegra() {
        System.out.println("Regra modificada: Dante começa com 5 cartas.");
    }

    public void contarHistoria(){
        System.out.println("Nome: Dante");
        System.out.println("Descrição: Altera quantidade de cartas.");
        System.out.println("Idade: 224");
        System.out.println("O jogador começa com 5 cartas ao invés de 7.");
    }

}