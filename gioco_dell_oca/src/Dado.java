import java.util.Random;

// Il dado implementa l'interfaccia Lanciabile.
public class Dado implements Lanciabile {
    private int facce;
    private Random random;

    public Dado() {
        this(6); // richiama l'altro costruttore
    }

    public Dado(int facce) {
        this.facce = facce;
        this.random = new Random();
    }

    @Override
    public int lancia() {

        return random.nextInt(facce) + 1; // da 1 a facce
    }
}
