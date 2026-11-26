public class Personagem3 extends Jogador {

    public Personagem3 (String nome) {
        super(nome);
    }

    public void adicionarRegra(){
        quantidade_cartas = 7;
    }

    public void contarHistoria(){
        System.out.println("Nome: Cornélius");
        System.out.println("Descrição: Possui capacidade de se salvar em situações difíceis.");
        System.out.println("Idade: 127");
        System.out.println("O jogador consegue eliminar 3 cartas caso chegue a 25 ou mais uma vez por partida.");
        //caso a eliminação das 3 cartas ainda resulte em um número maior que 24, então o jogador será eliminado
    }
}