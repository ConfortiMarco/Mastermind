class Giocatore {
    String nome;
    int mancheGiocate;
    int mancheVinte;
    int manchePerse;
    int tentativiTotali;
    double mediaTentativi;

    public Giocatore(String nome) {
        this.nome = nome;
        this.mancheGiocate = 0;
        this.mancheVinte = 0;
        this.manchePerse = 0;
        this.tentativiTotali = 0;
        this.mediaTentativi = 0.0;
    }
}