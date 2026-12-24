/**
 * 
 * La classe Tentativo contiene tutto quello che riguarda 
 * un tentativo di gioco da parte dell'utente. Quindi contiene
 * una sola combinazione e la stringa di indizi per quella combinazione.
 * 
 * @author Paolo Carnelli
 * @author Marco Conforti
 * @version 23.12.2026
 * 
 */
class Tentativo {
    Combinazione combinazione;
    String indizi;

    public Tentativo(Combinazione combinazione, String indizi) {
        this.combinazione = combinazione;
        this.indizi = indizi;
    }
}