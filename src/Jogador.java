import java.util.*;

class Jogador{
    Scanner op = new Scanner (System.in);
    
    ArrayList <String> personagens = new ArrayList<>();
	{
	personagens.add("Dante");
	personagens.add("Iris");
	personagens.add("Cornélius");
}

static ArrayList <String> personagens_escolhidos = new ArrayList<>();
   
    private String personagem;
    protected int quantidade_cartas;
    private String nome;

    
    
    //método construtor
    public Jogador (String nome)
    {
        this.nome = nome;
    }
    
    
    
       public String pensarEstrategia(String cartaAtual)
{
    String[] cartas_na_mesa = cartaAtual.split(" ");

    boolean possuiCartaValida = false;


    for(int i = 0; i < cartas_mao.size(); i++)
    {
        String[] verificar = cartas_mao.get(i).split(" ");

        if(cartas_na_mesa[0].equals(verificar[0])||cartas_na_mesa[1].equals(verificar[1]))
        {
            possuiCartaValida = true;
            break;
        }
    }


    if(!possuiCartaValida)
    {
        System.out.println("Você não possui cartas válidas.");
        return null;
    }

    while(true)
    {
        System.out.println("Suas cartas: " + cartas_mao);
        System.out.println("Qual carta você deseja jogar?");

        String escolha = op.nextLine();

        String[] carta_escolhida = escolha.split(" ");

        
        if(!cartas_mao.contains(escolha))
        {
            System.out.println("Você não possui essa carta.");
            continue;
        }

        if(cartas_na_mesa[0].equals(carta_escolhida[0])||cartas_na_mesa[1].equals(carta_escolhida[1]))
        {
            System.out.println("Carta válida!");
            return escolha;
        }
        else
        {
            System.out.println("Carta inválida. Escolha outra.");
        }
    }
}

    
    
    public void aplicarEstrategia(String cartaAtual, ArrayList <String> baralho, ArrayList <String> cartas_na_mesa)
    {
        String escolha = pensarEstrategia(cartaAtual);
        if(escolha!=null)
        {
            cartas_mao.remove(escolha);
            cartas_na_mesa.add(escolha);
        }
        else{
            int indice = new java.util.Random().nextInt(baralho.size());
            cartas_mao.add(baralho.get(indice));
            baralho.remove(indice);
            
      
        }
    }
    
    
    
    
    public void setPersonagem(int idPersonagem) {
    
        //adicionar um método Exception 
    while (personagens_escolhidos.contains(personagens.get(idPersonagem))) {
        System.out.println("Opção inválida ou personagem já escolhido. Digite 0, 1 ou 2:");
        idPersonagem = op.nextInt();
    }

    this.personagem = personagens.get(idPersonagem);
    personagens_escolhidos.add(personagem);
    

}
    
    
    public String getPersonagem(){
        return personagem;
    }
    
    public String getNome()
    {
        return nome;
    }
    
    static public void NomesJogadores (Jogador a, Jogador b, Jogador c)
    
    {
                    System.out.println("Nome = "+a);
            System.out.println("Nome = "+b.nome);
            System.out.println("Nome = "+c.nome);
        
    }
    
    
    @Override
    public String toString(){
        return this.nome;
    }
        
    
    
    ArrayList <String> cartas_mao = new ArrayList<>();
    
    public void adicionarCartas_Mao( ArrayList <String> baralho)
    {
        if(this.personagem.equals(personagens.get(0)))
        {
            for(int i=1; i<=5; i++)
            {
                int indice = new java.util.Random().nextInt(baralho.size());
                cartas_mao.add(baralho.get(indice));
                baralho.remove(indice);
            }
        }
        
        else{
            for(int i=1; i<=7; i++)
            {
                int indice = new java.util.Random().nextInt(baralho.size());
                cartas_mao.add(baralho.get(indice));
                baralho.remove(indice);
            }
        }
        
    }
}

