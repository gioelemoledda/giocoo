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
