class Personagem3 extends Jogador {
    
    {
    quantidade_cartas=7;
    }
    
    private int salvamento=1;
    
    public boolean usarSalvamento()
    {
        if(quantidade_cartas>24&&quantidade_cartas<28&&salvamento>0)
        {
            quantidade_cartas-=3;
            salvamento--;
            System.out.println("Três cartas foram eliminadas. Cartas restantes: " + quantidade_cartas);
            return true;
        }
        return false;
    }
    
    
    public void getSalvamento(){
        System.out.println("Salvamentos restantes: " + salvamento);
    }
    
    
    public Personagem3 (String nome)
    {
        super(nome);
    }
    
    
    
    public void contarHistoria(){
        System.out.println("Nome: Cornélius");
        System.out.println("Descrição: Possui capacidade de se salvar em situações difíceis.");
        System.out.println("Idade: 127");
        System.out.println("O jogador consegue eliminar 3 cartas caso chegue a 25 ou mais uma vez por partida.");
        //caso a eliminação das 3 cartas ainda resulte em um número maior que 24, então o jogador será eliminado
    }
}
