public class CasellaOca extends Casella {

    public CasellaOca(int numero) {
        super(numero);
    }

    // Sull'oca si avanza ancora dello stesso numero uscito sul dado.
    @Override
    public int applicaEffetto(int risultatoDado) {
        System.out.println(" OCA! Avanzi ancora di " + risultatoDado + " caselle.");
        return risultatoDado;
    }

    @Override
    public String toString() {
        return "Oca " + super.toString();
    }
}