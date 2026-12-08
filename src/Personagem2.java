import java.util.ArrayList;

public final class Personagem2 extends Jogador {

    /// Metodo construtor
    public Personagem2 (String nome) {
        super(nome);
        setPersonagem(1);
    }

    private int defesa = 2;

    public boolean usarDefesa() {
        if (defesa > 0) {
            System.out.println(getNome() + " (Iris), você foi bloqueada! Deseja usar sua defesa? (Restam " + defesa + ") [S/N]");
            String resp = op.nextLine();
            if (resp.equalsIgnoreCase("S")) {
                defesa -= 1;
                System.out.println("Iris conseguiu evitar o bloqueio. Defesas restantes: " + defesa);
                return true;
            }
        }
        return false;
    }

    public void getDefesa() {
        System.out.println("Possui " + defesa + " defesas restantes.");
    }

    @Override
    public boolean modificaRegra(ArrayList<String> cartas_na_mesa) {
        return usarDefesa();
    }

    public void resetarHabilidade() {
        this.defesa = 2;
    }

    public void contarHistoria(){
        System.out.println("Nome: Iris");
        System.out.println("Descrição: Consegue se defender de ataques.");
        System.out.println("Idade: 198");
        System.out.println("O jogador consegue impedir de ser bloqueado em até 2 vezes por partida.");
    }
}
