import java.util.Scanner;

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
        String input;
        while (true) {
            System.out.print(messaggio);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Errore: il campo non può essere vuoto. Riprova.");
        }
    }

    int leggiInteroInRange(String messaggio, int min, int max) {
        while (true) {
            int valore = verificaIntero(messaggio);
            if (valore >= min && valore <= max) {
                return valore;
            }
            System.out.println("Errore: il numero deve essere compreso tra " + min + " e " + max);
        }
    }
}
