<<<<<<< HEAD
ArrayList<Giocatore> giocatori = new ArrayList<Giocatore>();
System.out.println("Nome giocatore 1:");
giocatori.add(new Giocatore(tastiera.nextLine()));
System.out.println("Nome giocatore 2:");
giocatori.add(new Giocatore(tastiera.nextLine()));


System.out.println("Vince chi arriva alla casella 40!");

int turno = 0;
boolean finito = false;

while (!finito) {
    Giocatore g = giocatori.get(turno);

    System.out.println("Tocca a" + g.getNome() + )
=======
import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner tastiera = new Scanner(System.in);
        Dado dado = new Dado();

        ArrayList caselle = new ArrayList();
        for(int i = 1; i <= 40; i++){
            if(i % 9 == 0){
                caselle.add(new CasellaOca(i));
            } else if (i == 13 || i == 27 || i == 34){
                caselle.add(new CasellaTrappola(i,3));
            } else {
                caselle.add(new CasellaNormale(i));
            }
        }
    }
}
>>>>>>> 9c6d07a8a5bbc8025029e394f4d039caf1a49ebf
