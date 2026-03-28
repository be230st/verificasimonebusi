package gioco;

import gioco.personaggi.*;
import gioco.utils.GiocoUtils;

public class GiocoMain {
    public static void main(String[] args) {
        Guerriero guerriero = new Guerriero("Pietro", 1, 100);
        
        Mago mago = new Mago("Giorgio", 6, 8);

        Personaggio[] personaggi = { guerriero, mago };

        GiocoUtils.stampaStauts(personaggi[0]);
        System.out.println("-----------------------------------------");
        GiocoUtils.stampaStauts(personaggi[1]);
        }
    }
