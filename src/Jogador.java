import java.util.ArrayList;
import java.util.Scanner;

public class Jogador{
    ArrayList <String> personagens = new ArrayList<>();
    {
        personagens.add("Dante");
        personagens.add("Iris");
        personagens.add("Cornélius");
    }

    static ArrayList <String> lista_dos_jogadores = new ArrayList<>();

    protected String personagem;
    protected int quantidade_cartas;
    protected String nome;

    public Jogador (String nome) {
        this.nome = nome;
    }

    public void setPersonagem (int idPersonagem) {
        Scanner op1 = new Scanner (System.in);
        int a = lista_dos_jogadores.size();

        if (a==0) {
            this.personagem = personagens.get(idPersonagem);
            lista_dos_jogadores.add(personagem);
        } else {
            while (lista_dos_jogadores.contains(personagens.get(idPersonagem))) {
                System.out.println("O personagem desejado já foi escolhido. Selecione outro.");
                idPersonagem=op1.nextInt();
            }

            this.personagem=personagens.get(idPersonagem);
            lista_dos_jogadores.add(personagem);
        }

    }

    public String getPersonagem(){
        return personagem;
    }

    public String getNome() {
        return nome;
    }

    public static void NomesJogadores (Jogador a, Jogador b, Jogador c) {
        System.out.println("Nome = " + a.nome);
        System.out.println("Nome = " + b.nome);
        System.out.println("Nome = " + c.nome);
    }

    @Override
    public String toString(){
        return this.nome;
    }

}