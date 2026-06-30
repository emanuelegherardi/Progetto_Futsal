# FutsalToscana Emanuele Gherardi

Web application per la gestione e visualizzazione di recensioni sui palazzetti della Serie C1 di Futsal Toscana 2025/26. Accesso riservato a utenti autenticati.

## Funzionalità

- Visualizzazione delle 14 squadre iscritte al campionato
- Filtro squadre per provincia o nome
- Podio delle squadre meglio votate
- Scheda di dettaglio per ogni squadra/palazzetto
- Scrittura e lettura recensioni
- Voto su 4 categorie: pavimento, spogliatoi, gradinata, parcheggio
- Login e gestione sessione

## Stack tecnologico

- Java 17
- Jakarta Servlet 6.0 + JSP 3.1 + JSTL 3.0
- MySQL (driver `mysql-connector-j` 8.3.0)
- Maven (packaging WAR)
- Tomcat come servlet container

## Architettura

Il progetto segue il pattern **MVC**:

| Livello | Componenti | Ruolo |
|---|---|---|
| View | `home.jsp`, `dettaglio.jsp`, `login.jsp` | Generano l'HTML con JSTL |
| Controller | `HomeServlet`, `DettaglioServlet`, `RecensioneServlet`, `LoginServlet`, `LogoutServlet` | Gestiscono le richieste HTTP |
| Model/DAO | `SquadraDAO`, `RecensioneDAO`, `UtenteDAO` | Leggono/scrivono sul database |
| Model/POJO | `Squadra.java`, `Recensione.java` | Rappresentano i dati |
| DB | MySQL (`futsaltoscana`) | Persistenza |

L'accesso al sito è protetto da `FiltroAuth`, un filtro Servlet applicato a tutte le richieste (`/*`) che reindirizza al login chi non ha una sessione attiva.

## Struttura del progetto

```
src/main/java/it/futsaltoscana/
├── db/         → connessione JDBC al database
├── model/      → POJO (Squadra, Recensione)
├── dao/        → accesso ai dati (SquadraDAO, RecensioneDAO, UtenteDAO)
└── servlet/    → controller HTTP + filtro di autenticazione

src/main/webapp/
├── index.jsp           → redirect automatico a /home
├── css/stile.css        → stili grafici
└── WEB-INF/
    ├── web.xml
    └── jsp/             → home, dettaglio, login
```

## Database

Database `futsaltoscana` con tre tabelle:

- **squadra** — anagrafica squadre e palazzetti (sola lettura dall'app)
- **recensione** — recensioni collegate a una squadra (`squadra_id`), con voto generale e voti per categoria
- **utente** — credenziali di accesso

Lo script di creazione/popolamento si trova in [futsaltoscana.sql](futsaltoscana.sql).

## Avvio del progetto

1. Creare il database eseguendo `futsaltoscana.sql` su MySQL
2. Verificare le credenziali di connessione in [DBConn.java](src/main/java/it/futsaltoscana/db/DBConn.java) (di default `root` senza password su `localhost:3306`)
3. Compilare il progetto con Maven:
   ```
   mvn clean package
   ```
4. Deployare il file `.war` generato (`target/futsaltoscana.war`) su Tomcat
5. Accedere da browser all'indirizzo dell'applicazione: si verrà reindirizzati automaticamente alla pagina di login

## Note

Versione interamente server-side: navigazione, filtri e autenticazione sono gestiti lato server tramite Servlet e JSP, senza chiamate API o rendering JavaScript.
