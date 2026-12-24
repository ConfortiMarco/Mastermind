/**
 * 
 * La classe Giocatore ha il combito di mantenere tutto le informazioni
 * riguardanti l'utente come nome, manche giocate, manche vinte, ecc...
 * La classe ha anche il compito di aggiornare e stamper le informazioni.
 * 
 * @author Paolo Carnelli
 * @author Marco Conforti
 * @version 23.12.2026
 * 
 */
class Giocatore {
    String nome;
    int mancheGiocate;
    int mancheVinte;
    int manchePerse;
    int tentativiTotali;
    int tentativiMancheVinte;

    public Giocatore(String nome) {
        this.nome = nome.isBlank() ? "Sconosciuto" : nome;
        mancheGiocate = 0;
        mancheVinte = 0;
        manchePerse = 0;
        tentativiTotali = 0;
        tentativiMancheVinte = 0;
    }

    void aggiornaStatistiche(boolean vinta, int tentativiUsati) {
        mancheGiocate++;
        tentativiTotali += tentativiUsati;
        if (vinta) {
            mancheVinte++;
            tentativiMancheVinte += tentativiUsati;
        } else {
            manchePerse++;
        }
    }

    void stampaStatistiche() {
        System.out.println("\nStatistiche del giocatore:");
        System.out.println("Nome: " + nome);
        System.out.println("Manche giocate: " + mancheGiocate);
        System.out.println("Manche vinte: " + mancheVinte);
        System.out.println("Manche perse: " + manchePerse);
        System.out.println("Tentativi utilizzati: " + tentativiTotali);
        if (mancheVinte > 0) {
            double mediaVinte = (double) tentativiMancheVinte / mancheVinte;
            System.out.println("Media tentativi nelle manche vinte: "+mediaVinte);
        } else {
            System.out.println("Media tentativi nelle manche vinte: non disponibile");
        }
    }
}