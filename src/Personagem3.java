import java.util.ArrayList;

public final class Personagem3 extends Jogador {

    public Personagem3 (String nome) {
        super(nome);
        setPersonagem(2);
    }

    private int salvamento = 1;

    public boolean usarSalvamento(ArrayList<String> cartas_na_mesa) {
        if (cartas_mao.size() >= 25 && salvamento > 0) {
            salvamento--;
            for (int i = 0; i < 3 && !cartas_mao.isEmpty(); i++) {
                cartas_na_mesa.add(cartas_mao.remove(cartas_mao.size() - 1));
            }
            this.quantidade_cartas = cartas_mao.size();
            System.out.println("Três cartas foram eliminadas. Cartas restantes: " + quantidade_cartas);
            return quantidade_cartas <= 24;
        }
        return false;
    }

    public void getSalvamento(){
        System.out.println("Salvamentos restantes: " + salvamento);
    }

    @Override
    public boolean modificaRegra(ArrayList<String> cartas_na_mesa) {
        return usarSalvamento(cartas_na_mesa);
    }

    public void resetarHabilidade() {
        this.salvamento = 1;
    }

    public void contarHistoria(){
        System.out.println("Nome: Cornélius");
        System.out.println("Descrição: Possui capacidade de se salvar em situações difíceis.");
        System.out.println("Idade: 127");
        System.out.println("O jogador consegue eliminar 3 cartas caso chegue a 25 ou mais uma vez por partida.");
        //caso a eliminação das 3 cartas ainda resulte em um número maior que 24, então o jogador será eliminado
    }
}
