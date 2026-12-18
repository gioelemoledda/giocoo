public class CasellaClassica extends Casella {

    public CasellaClassica(int numero) {
        super(numero);
    }

    @Override
    public int applicaEffetto(int risultatoDado) {
        System.out.println("  Casella normale, non è successo niente.");
        return 0;
    }
}
