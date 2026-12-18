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
