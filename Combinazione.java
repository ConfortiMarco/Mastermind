/**
 * 
 * La classe Combinazione ha il compito di gestire i vari tipi di combinazinone,
 * serve per esempio a generare la combinazione da giocare o a confrontare 
 * delle combinazioni per poi dare gli indizi.
 * 
 * @author Paolo Carnelli
 * @author Marco Conforti
 * @version 23.12.2026
 * 
 */
class Combinazione {
    int[] combinazione;

    public Combinazione(int cifre) {
        this.combinazione = new int[cifre];
    }

    public Combinazione(int[] combinazione) {
        this.combinazione = combinazione;
    }

    void generaCombinazione(int numMax) {
        for (int i = 0; i < combinazione.length; i++) {
            combinazione[i] = (int) (Math.random() * numMax) + 1;
        }
    }

    String confrontaCombinazioni(Combinazione altra) {
        int[] inserita = altra.combinazione;
        int postoGiusto = 0;
        int postoSbagliato = 0;

        boolean[] usataSegreta = new boolean[combinazione.length];
        boolean[] usataInserita = new boolean[inserita.length];

        // Giuste in pos giusta
        for (int i = 0; i < combinazione.length; i++) {
            if (inserita[i] == combinazione[i]) {
                postoGiusto++;
                usataSegreta[i] = true;
                usataInserita[i] = true;
            }
        }

        // Giuste in pos sbagliata
        for (int i = 0; i < inserita.length; i++) {
            if (!usataInserita[i]) {
                for (int j = 0; j < combinazione.length; j++) {
                    if (!usataSegreta[j] && inserita[i] == combinazione[j]) {
                        postoSbagliato++;
                        usataSegreta[j] = true;
                        break;
                    }
                }
            }
        }
        //nun c'è sta nulla
        if (postoGiusto == 0 && postoSbagliato == 0) {
            return "-";
        }

        String indizi = "";
        for (int i = 0; i < postoGiusto; i++) {
            indizi += "X";
        }
        for (int i = 0; i < postoSbagliato; i++) {
            indizi += "0";
        }
        return indizi;
    }

    boolean ugualeA(Combinazione altra) {
        if (this.combinazione.length != altra.combinazione.length) {
            return false;
        }
        for (int i = 0; i < combinazione.length; i++) {
            if (this.combinazione[i] != altra.combinazione[i]) {
                return false;
            }
        }
        return true;
    }

    String comeTesto() {
        String testo = "";
        for (int i = 0; i < combinazione.length; i++) {
            testo += combinazione[i];
        }
        return testo;
    }
}