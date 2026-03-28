package gioco.personaggi;

public class Mago extends Personaggio {
    public Mago(String nome, int livello, int puntivita) {
        super(nome, livello, puntivita);

    }

    @Override
    public void attacca() {
        System.out.println("il mago sta attaccando");
        
    }

    @Override
    public void difendi() {
        System.out.println("il mago si sta difendendo");
        
    }
}