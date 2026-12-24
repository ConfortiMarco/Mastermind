/**
 * 
 * La classe Mastermind ha il compito di unire tutte le altre classi e
 * di far funzionare effettivamente il gioco. 
 * 
 * @author Paolo Carnelli
 * @author Marco Conforti
 * @version 23.12.2026
 * 
 */
class Mastermind {
    Giocatore giocatore;
    Difficolta difficolta;
    Combinazione combinazione;
    Tentativo[] tentativi;
    int numTentativi;
    int tentativiUsati;
    int cifre;
    int numMax;
    ScannerUtilities scanner = new ScannerUtilities();

    public Mastermind(Giocatore giocatore, Difficolta difficolta, int cifre, int numMax, int numTentativi) {
        this.giocatore = giocatore;
        this.difficolta = difficolta;
        this.cifre = cifre;
        this.numMax = numMax;
        this.numTentativi = numTentativi;
        this.tentativiUsati = 0;

        this.combinazione = new Combinazione(cifre);
        this.combinazione.generaCombinazione(numMax);

        this.tentativi = new Tentativo[numTentativi];
    }

    boolean combinazioneGiaUsata(Combinazione nuova) {
        for (int i = 0; i < tentativiUsati; i++) {
            if (tentativi[i].combinazione.ugualeA(nuova)) {
                return true;
            }
        }
        return false;
    }

    void stampaStatoManche() {
        System.out.println("========================================");
        System.out.println("Combinazione segreta: ????");
        System.out.println("Nr.\tCodice\tIndizi");
        for (int i = 0; i < tentativiUsati; i++) {
            System.out.println((i + 1) + "\t" + tentativi[i].combinazione.comeTesto() + "\t" + tentativi[i].indizi);
        }
        System.out.println("Tentativi utilizzati: " + tentativiUsati);
        System.out.println("Tentativi a disposizione: " + (numTentativi - tentativiUsati));
        System.out.println("========================================");
    }

    void gioca() {
        System.out.println("\nDifficoltà: " + difficolta);
        System.out.println("Indovina una combinazione di " + cifre + " cifre (da 1 a " + numMax + ").");
        System.out.println("X = cifra nella posizione corretta, 0 = cifra nella posizione sbagliata, - = nessuna cifra presente");

        stampaStatoManche();

        Combinazione combInserita;

        do {
            int[] numeriInseriti = scanner.leggiCombinazione("Combinazione: ", cifre, numMax);
            combInserita = new Combinazione(numeriInseriti);

            if (combinazioneGiaUsata(combInserita)) {
                System.out.println("Combinazione già utilizzata. Riprova.");
                continue;
            }

            String indizi = combinazione.confrontaCombinazioni(combInserita);
            tentativi[tentativiUsati] = new Tentativo(combInserita, indizi);
            tentativiUsati++;

            stampaStatoManche();

        } while (tentativiUsati < numTentativi && !combInserita.ugualeA(combinazione)) ;

        if (combInserita.ugualeA(combinazione)) {
            System.out.println("Complimenti " + giocatore.nome + "! Hai indovinato in " + tentativiUsati + " tentativi.");
        } else {
            System.out.println("Tentativi esauriti! Hai perso questa manche.");
        }
        System.out.println("Combinazione segreta: " + combinazione.comeTesto());

        giocatore.aggiornaStatistiche(combInserita.ugualeA(combinazione), tentativiUsati);
    }
}