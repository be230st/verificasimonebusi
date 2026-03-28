package gioco.utils;

import gioco.personaggi.*;

public class GiocoUtils {
    public static void stampaStauts(Personaggio a) {
        System.out.println("personaggio: " + a.nome + "\nlivello: " + a.livello + "\npunti vita: " + a.puntivita);
        a.attacca();
        a.difendi();

    }
}
