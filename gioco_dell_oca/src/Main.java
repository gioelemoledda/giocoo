import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        Dado dado = new Dado();

        // Tabellone: 40 caselle (oca ogni 9, trappole su 13, 27 e 34)
        ArrayList<Casella> caselle = new ArrayList<Casella>();
        for (int i = 1; i <= 40; i++) {
            if (i % 9 == 0) {
                caselle.add(new CasellaOca(i));
            } else if (i == 13 || i == 27 || i == 34) {
                caselle.add(new CasellaTrappola(i, 3));
            } else {
                caselle.add(new CasellaClassica(i));
            }
        }

        // Due giocatori
        ArrayList<Giocatore> giocatori = new ArrayList<Giocatore>();
        System.out.print("Nome giocatore 1: ");
        giocatori.add(new Giocatore(tastiera.nextLine()));
        System.out.print("Nome giocatore 2: ");
        giocatori.add(new Giocatore(tastiera.nextLine()));

        System.out.println("Vince chi arriva alla casella 40!");

        int turno = 0;
        boolean finito = false;

        while (!finito) {
            Giocatore g = giocatori.get(turno);

            System.out.println("\nTocca a " + g.getNome() + ". Premi INVIO per lanciare il dado...");
            tastiera.nextLine();

            int risultato = dado.lancia();
            System.out.println("Esce " + risultato);

            int nuova = g.getPosizione() + risultato;

            if (nuova >= 40) {
                nuova = 40;
                finito = true;
            } else {
                // polimorfismo: ogni casella ha un effetto diverso
                Casella casella = caselle.get(nuova - 1);
                nuova = nuova + casella.applicaEffetto(risultato);

                if (nuova < 1) {
                    nuova = 1;
                }
                if (nuova >= 40) {
                    nuova = 40;
                    finito = true;
                }
            }

            g.setPosizione(nuova);
            System.out.println(g);

            if (finito) {
                System.out.println("\n*** " + g.getNome() + " HA VINTO! ***");
            } else {
                turno = (turno + 1) % giocatori.size();
            }
        }
    }
}
