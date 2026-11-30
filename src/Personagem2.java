
class Personagem2 extends Jogador {
    
    {
        quantidade_cartas=7;
    }
    
    private int defesa=2;
    
    public boolean usarDefesa ()
    {
        if(defesa>0)
        {
        defesa-=1;
        System.out.println("Iris conseguiu evitar o bloqueio. Defesas restantes: " + defesa);
        return true;
        }
        
        return false;
    }
    
    
    public void getDefesa()
    {
        System.out.println("Iris possui " + defesa + " defesas restantes.");
    }
    
    ////método construtor
    public Personagem2 (String nome)
    {
        super(nome);
    }
    
   
    
    public void contarHistoria(){
        System.out.println("Nome: Iris");
        System.out.println("Descrição: Consegue se defender de ataques.");
        System.out.println("Idade: 198");
        System.out.println("O jogador consegue impedir de ser bloqueado em até 2 vezes por partida.");
    }
}
