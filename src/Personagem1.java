public class Personagem1 extends Jogador {

    public Personagem1 (String nome) {
        super(nome);
    }

    public void adicionarRegra(){
        quantidade_cartas = 5;
    }

    public void contarHistoria(){
        System.out.println("Nome: Dante");
        System.out.println("Descrição: Altera quantidade de cartas.");
        System.out.println("Idade: 224");
        System.out.println("O jogador começa com 5 cartas ao invés de 7.");
    }

}