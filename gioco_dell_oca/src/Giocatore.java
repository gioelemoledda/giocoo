public class Giocatore {
    // attributo static: conta quanti giocatori sono stati creati
    private static int numeroGiocatori = 0;

    private String nome;
    private int posizione;

    public Giocatore(String nome) {
        this.nome = nome;
        this.posizione = 0; // si parte da fuori dal tabellone
        numeroGiocatori++;
    }

    public String getNome() {
        return nome;
    }

    public int getPosizione() {
        return posizione;
    }

    public void setPosizione(int posizione) {
        this.posizione = posizione;
    }

    public static int getNumeroGiocatori() {
        return numeroGiocatori;
    }

    @Override
    public String toString() {
        return nome + " (casella " + posizione + ")";
    }
}