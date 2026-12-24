import java.util.Scanner;
/**
 * 
 * La classe ScannerUtilities ha lo scopo di operare con gli input dell'utente.
 * Controlla, per esempio, l'inserimento di un intero o di una stringa finch'essa non
 * è effettivamente non vuota.
 * 
 * @author Paolo Carnelli
 * @author Marco Conforti
 * @version 23.12.2026
 * 
 */
class ScannerUtilities {
    Scanner scanner = new Scanner(System.in);

    int verificaIntero(String messaggio) {
        System.out.print(messaggio);
        while (!scanner.hasNextInt()) {
            System.out.println("Errore: devi inserire un numero intero valido.");
            scanner.nextLine();
            System.out.print(messaggio);
        }

        int valore = scanner.nextInt();
        scanner.nextLine();
        return valore;
    }

    String leggiStringa(String messaggio) {
        System.out.print(messaggio);
        String input = scanner.nextLine().trim();
        while (input.isEmpty()) {
            System.out.println("Errore: il campo non può essere vuoto. Riprova.");
            System.out.print(messaggio);
            input = scanner.nextLine().trim();
        }
        return input;
    }

    int leggiInteroInRange(String messaggio, int min, int max) {
        int valore = verificaIntero(messaggio);
        while (valore < min || valore > max) {
            System.out.println("Errore: il numero deve essere compreso tra " + min + " e " + max);
            valore = verificaIntero(messaggio);
        }
        return valore;
    }

    boolean leggiConferma(String messaggio) {
        String input = leggiStringa(messaggio);
        while (!input.equalsIgnoreCase("s") && !input.equalsIgnoreCase("n")) {
            System.out.println("Errore: inserisci 's' per sì oppure 'n' per no.");
            input = leggiStringa(messaggio);
        }
        if (input.equalsIgnoreCase("s")) {
            return true;
        }else{
            return false;
        }
        
    }

    int[] leggiCombinazione(String messaggio, int cifre, int numMax) {
        String input = leggiStringa(messaggio);
        int[] risultato = verificaCombinazione(input, cifre, numMax);
        while (risultato == null) {
            input = leggiStringa(messaggio);
            risultato = verificaCombinazione(input, cifre, numMax);
        }
        return risultato;
    }

    int[] verificaCombinazione(String combinazioneInserita, int cifre, int numMax) {
        if (combinazioneInserita.length() != cifre) {
            System.out.println("Combinazione non valida. Inserisci " + cifre + " cifre da 1 a " + numMax + ".");
            return null;
        }

        int[] combinazione = new int[cifre];

        for (int i = 0; i < cifre; i++) {
            char c = combinazioneInserita.charAt(i);

            if (!Character.isDigit(c)) {
                System.out.println("Combinazione non valida. Inserisci solo numeri.");
                return null;
            }

            int cifra = Integer.parseInt(String.valueOf(c));
            if (cifra < 1 || cifra > numMax) {
                System.out.println("Combinazione non valida. Inserisci " + cifre + " cifre da 1 a " + numMax + ".");
                return null;
            }

            combinazione[i] = cifra;
        }

        return combinazione;
    }
}