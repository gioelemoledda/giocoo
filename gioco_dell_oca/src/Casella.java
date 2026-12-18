// Classe astratta: ogni casella ha un numero e un effetto diverso.
public abstract class Casella {
    protected int numero;

    public Casella(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    // Restituisce di quante caselle il giocatore si deve spostare
// (positivo = avanti, negativo = indietro, 0 = niente).
// Ogni sottoclasse lo fa a modo suo (polimorfismo).
    public abstract int applicaEffetto(int risultatoDado);

    @Override
    public String toString() {
        return "Casella " + numero;
    }
}