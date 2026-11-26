public class Personagem2 extends Jogador {

    public Personagem2 (String nome) {
        super(nome);
    }

    public void adicionarRegra(){
        quantidade_cartas = 7;
    }

    public void contarHistoria(){
        System.out.println("Nome: Iris");
        System.out.println("Descrição: Consegue se defender de ataques.");
        System.out.println("Idade: 198");
        System.out.println("O jogador consegue impedir de ser bloqueado em até 2 vezes por partida.");
    }
}