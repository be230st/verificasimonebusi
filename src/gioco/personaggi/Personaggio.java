package gioco.personaggi;

public abstract class Personaggio {
    public String nome;
    public int livello;
    public int puntivita;

    public Personaggio(String nome, int livello, int puntivita) {
        this.nome = nome;
        this.livello = livello;
        this.puntivita = puntivita;

    }

    public abstract void attacca();

    public abstract void difendi();
}
