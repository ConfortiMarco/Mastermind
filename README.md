# Mastermind

## Descrizione

Mastermind è un gioco in cui bisogna indovinare una combinazione segreta di cifre generata casualmente dal computer.

All'inizio della partita il giocatore inserisce il proprio nome e sceglie il livello di difficoltà. In base alla difficoltà scelta, cambiano la lunghezza della combinazione, le cifre utilizzabili e il numero di tentativi disponibili.

Dopo ogni tentativo, il programma fornisce alcuni indizi per aiutare il giocatore a trovare la combinazione corretta.

È possibile giocare più manche consecutive. Al termine della partita vengono mostrate le statistiche complessive.

## Livelli di difficoltà

Il gioco prevede tre livelli:

| Livello | Lunghezza combinazione | Cifre disponibili | Tentativi |
|:---:|:---:|:---:|:---:|
| Facile | 4 | Da 1 a 4 | 12 |
| Medio | 4 | Da 1 a 6 | 10 |
| Difficile | 5 | Da 1 a 8 | 10 |

La combinazione segreta viene generata casualmente e può contenere anche cifre ripetute.

## Sistema degli indizi

Dopo ogni tentativo, il programma restituisce degli indizi:

- `X`: cifra corretta nella posizione corretta.
- `O`: cifra presente nella combinazione segreta, ma nella posizione sbagliata.
- `-`: nessuna delle cifre inserite è presente nella combinazione segreta.

Le `X` vengono sempre mostrate prima delle `O`.

È importante gestire correttamente le cifre ripetute: ogni occorrenza nella combinazione segreta può essere conteggiata una sola volta. Inoltre, le cifre nella posizione corretta hanno la precedenza su quelle nella posizione sbagliata.

### Esempio

Supponendo che la combinazione segreta sia `1231`:

| Combinazione inserita | Indizi |
|:---:|:---:|
| `4566` | `-` |
| `4441` | `X` |
| `1111` | `XX` |
| `1122` | `XOO` |
| `1321` | `XXOO` |
| `2311` | `XOOO` |
| `1231` | `XXXX` |

## Svolgimento della partita

Una partita si svolge nel seguente modo:

1. Il giocatore inserisce il proprio nome.
2. Sceglie il livello di difficoltà.
3. Il computer genera una combinazione segreta.
4. Il giocatore inserisce una combinazione per provare a indovinarla.
5. Il programma controlla l'inserimento e, se valido, calcola gli indizi.
6. Vengono mostrati tutti i tentativi effettuati durante la manche e i relativi indizi.
7. Il gioco continua fino a quando il giocatore indovina oppure esaurisce i tentativi.
8. Al termine viene mostrato il risultato della manche e la combinazione segreta.
9. Il giocatore può decidere se iniziare una nuova manche oppure terminare la partita.

### Controllo degli inserimenti

Ogni combinazione inserita viene controllata prima di essere considerata un tentativo.

Deve rispettare queste condizioni:

- Avere la lunghezza richiesta dal livello scelto.
- Contenere solamente cifre consentite.
- Non essere già stata inserita nella manche corrente.

Se una combinazione non è valida oppure è già stata utilizzata, viene mostrato un messaggio di errore e il giocatore deve inserirne un'altra.

Questi inserimenti non vengono conteggiati e non riducono il numero di tentativi disponibili.

## Statistiche finali

Quando il giocatore decide di terminare la partita, il programma mostra un riepilogo contenente:

- Nome del giocatore.
- Numero totale di manche giocate.
- Numero di manche vinte.
- Numero di manche perse.
- Numero totale di tentativi utilizzati.
- Media dei tentativi necessari per vincere una manche.

La media viene calcolata solamente sulle manche vinte e viene mostrata con due cifre decimali.

Se il giocatore non ha vinto nessuna manche, la media viene indicata come non disponibile.

## Struttura del progetto

Il progetto è suddiviso in diverse classi, ognuna con un compito specifico.

| Classe / Enumerativo | Descrizione |
|---|---|
| `Giocatore` | Contiene il nome del giocatore e le informazioni necessarie per calcolare le statistiche. |
| `Combinazione` | Gestisce le combinazioni, la generazione casuale e il calcolo degli indizi. |
| `Tentativo` | Memorizza la combinazione inserita dal giocatore e gli indizi ottenuti. |
| `Mastermind` | Gestisce lo svolgimento di una singola manche. |
| `ScannerUtilities` | Contiene i metodi per leggere e controllare gli inserimenti da tastiera. |
| `MastermindTest` | Contiene il metodo `main` e permette di avviare e gestire l'intera partita. |
| `Difficolta` | Enumerativo che rappresenta i tre livelli di difficoltà. |

### Organizzazione delle cartelle

```text
Mastermind/
│
├── src/
│   ├── Giocatore.java
│   ├── Combinazione.java
│   ├── Tentativo.java
│   ├── Mastermind.java
│   ├── ScannerUtilities.java
│   ├── MastermindTest.java
│   └── Difficolta.java
│
├── README.md
└── .gitignore
```

## Test

I test effettuati sono documentati nel file [File Excel dei test](https://supsi-my.sharepoint.com/:x:/g/personal/marco_conforti_supsi_ch/cQrXzlIeC-7OS5skKZC0ODJ2EgUByV_PGjkN5KZ-FiIktml54g).