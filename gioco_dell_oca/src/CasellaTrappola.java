public class CasellaTrappola extends Casella {
    private int passiIndietro;

    public CasellaTrappola(int numero, int passiIndietro) {
        super(numero);
        this.passiIndietro = passiIndietro;
    }

    @Override
    public int applicaEffetto(int risultatoDado) {
        System.out.println("Sei caduto sulla casella TRAPPOLA...Torni indietro di " + passiIndietro + " caselle.");
        return passiIndietro;
    }

    @Override
    public String toString() {
        return "Trappola " + super.toString();
    }
}
