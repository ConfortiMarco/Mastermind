class Mastermind {
    Giocatore giocatore;
    Combinazione combinazione;
    int numTentativi;
    int cifre;
    int numMax;

    public Mastermind(Giocatore giocatore, Combinazione combinazione, int numTentativi, int cifre, int numMax) {
        this.giocatore = giocatore;
        this.combinazione = combinazione;
        this.numTentativi = numTentativi;
        this.cifre = cifre;
        this.numMax = numMax;
    }
}
