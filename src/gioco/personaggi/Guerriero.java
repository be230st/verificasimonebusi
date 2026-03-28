package gioco.personaggi;

public class Guerriero extends Personaggio {
    public Guerriero(String nome, int livello, int puntivita) {
        super(nome, livello, puntivita);

    }

    @Override
    public void attacca() {
        System.out.println("il guerriero sta attaccando");
        
    }

    @Override
    public void difendi() {
        System.out.println("il guerriero si sta difendendo");
        
    }
}