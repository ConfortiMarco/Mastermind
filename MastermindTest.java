public class MastermindTest {
    public static void main(String[] args) {
        ScannerUtilities scannerUtilities = new ScannerUtilities();
        String nomeGiocatore = scannerUtilities.leggiStringa("Inserisci il nome del giocatore: ");
        Giocatore giocatore = new Giocatore(nomeGiocatore);
        Mastermind mastermind;

        Difficolta[] opzioni = Difficolta.values();

        System.out.println("Scegli livello di difficoltà:");
        for (int i = 0; i < opzioni.length; i++) {
            System.out.println((i + 1) + ". " + opzioni[i]);
        }

        int scelta = scannerUtilities.leggiInteroInRange("Scelta: ", 1, opzioni.length);

        switch (scelta) {
            case 1:
                mastermind = new Mastermind(giocatore, null, 4, 4, 12);
                break;
            case 2:
                mastermind = new Mastermind(giocatore, null, 4, 6, 10);
                break;
            case 3:
                mastermind = new Mastermind(giocatore, null, 5, 8, 10);
                break;

            default:
                break;
        }
    }
}
