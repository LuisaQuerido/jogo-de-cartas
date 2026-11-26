import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner op = new Scanner (System.in);

        ///criar um método exception no caso do usuário digitar um valor diferente de {0,1,2}

        /*
        j1.setPersonagem(op.nextInt());
        j2.setPersonagem(op.nextInt());
        j3.setPersonagem(op.nextInt());

        System.out.println(j1.getPersonagem());
        System.out.println(j2.getPersonagem());
        System.out.println(j3.getPersonagem());
        */

        JogoDeCarta jc = new JogoDeCarta ();
        //System.out.println(jc.iniciarJogo());

        ArrayList<Jogador> jogador = jc.iniciarJogo()	;
        //System.out.println(jogador.get(0));

        Personagem1 d = new Personagem1 ("Dante");
        d.adicionarRegra();

        Personagem2 I = new Personagem2 ("Iris");

        Personagem3 c = new Personagem3 ("Cornélius");


        for (int i=0; i<3; i++) {
            int a = op.nextInt();
            jogador.get(i).setPersonagem(a);

            if (a==0) {
                jogador.get(i).quantidade_cartas=5;
            } else{
                jogador.get(i).quantidade_cartas=7;
            }
        }

        for(int i=0; i<3; i++) {
            System.out.println(jogador.get(i).getNome() + "-" + jogador.get(i).quantidade_cartas);
        }

        /*
        System.out.println("cartas = "+d.quantidade_cartas);
        System.out.println("cartas = "+i.quantidade_cartas);
        System.out.println("cartas = "+c.quantidade_cartas);
        */

    }
}