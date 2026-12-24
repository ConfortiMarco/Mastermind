/**
 * 
 * La classe Mastermind e' dove si testa effettivamente il gioco.
 * 
 * @author Paolo Carnelli
 * @author Marco Conforti
 * 
 */
public class MastermindTest {
    public static void main(String[] args) {
        ScannerUtilities scannerUtilities = new ScannerUtilities();
        String nomeGiocatore = scannerUtilities.leggiStringa("Nome giocatore: ");
        Giocatore giocatore = new Giocatore(nomeGiocatore);

        do {
            Mastermind mastermind = null;
            Difficolta[] opzioni = Difficolta.values();

            System.out.println("\nScegli il livello di difficoltà:");
            System.out.println("1. FACILE (4 cifre, da 1 a 4, 12 tentativi)");
            System.out.println("2. MEDIO (4 cifre, da 1 a 6, 10 tentativi)");
            System.out.println("3. DIFFICILE (5 cifre, da 1 a 8, 10 tentativi)");

            int scelta = scannerUtilities.leggiInteroInRange("Scelta: ", 1, opzioni.length);

            switch (scelta) {
                case 1:
                    mastermind = new Mastermind(giocatore, Difficolta.FACILE, 4, 4, 12);
                    break;
                case 2:
                    mastermind = new Mastermind(giocatore, Difficolta.MEDIA, 4, 6, 10);
                    break;
                case 3:
                    mastermind = new Mastermind(giocatore, Difficolta.DIFFICILE, 5, 8, 10);
                    break;
                default:
                    System.out.println("Errore");
                    break;
            }

            if (mastermind != null) {
                mastermind.gioca();
            }
        } while (scannerUtilities.leggiConferma("\nNuova manche (s/n)? "));

        giocatore.stampaStatistiche();
    }
}



