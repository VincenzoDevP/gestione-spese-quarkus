# Progetto: Sistema di Gestione delle Spese Personali

Benvenuti! Questo documento spiega in parole semplici a cosa serve e come funziona questo progetto.

## 📌 Cos'è questo progetto?
Immagina questo sistema come un "archivio intelligente" o un "cervello digitale" progettato per gestire un registro delle tue spese quotidiane. Al momento non possiede ancora un'interfaccia con pulsanti e colori (come ad esempio un'App sul cellulare), ma ha tutte le regole e i meccanismi necessari affinché un'applicazione possa funzionare e organizzare i conti. 

Nel mondo della tecnologia, sistemi come questo vengono chiamati **Backend**: lavorano "dietro le quinte", ricevendo gli ordini (le informazioni inviate) ed elaborando le risposte corrette.

## ✨ Quali funzioni mette a disposizione?
Come se fosse uno sportello bancario digitale, il nostro sistema è predisposto ad ascoltare e svolgere alcune specifiche richieste:
- **Aggiungere una nuova spesa**: memorizza cosa hai acquistato, la categoria (es. Cibo, Viaggi), e l'importo.
- **Consultare la lista**: restituisce tutto l'elenco delle transazioni passate.
- **Vedere una spesa precisa**: ti permette di cercare uno dei vecchi scontrini in base al suo numero identificativo.
- **Cancellare un errore**: elimina una registrazione che non vuoi più conservare.
- **Mostrare il totale**: fa la somma automatica di tutto l'importo che si è speso finora.
- **Testare la connessione (Ping)**: questo è un meccanismo molto utile per capire subito se l'applicazione è sveglia ed operativa.

## 🤝 Come comunica con noi?
Poiché lavora "dietro le quinte", non comunichiamo con esso cliccando in una finestra grafica sul computer, ma usando dei canali di comunicazione chiamati **API**. 

Pensa alle API come a una lingua universale che il nostro sistema comprende. È la medesima lingua che permette all'app del meteo che hai sul cellulare di richiedere ai server su Internet quali saranno le temperature di domani. Uno risponde, l'altro ascolta: noi facciamo alla nostra applicazione una domanda, e lei ci risponde fornendoci i nostri dati in un formato leggibile e ben ordinato.

## 💾 La peculiarità della "Memoria Corta"
Per mantenere il progetto molto snello, veloce e utile per le dimostrazioni, il sistema in questo momento memorizza i dati nella "memoria a breve termine" del computer. 

*Cosa significa?* 
Che quando l'applicazione è in esecuzione, conserverà e sommerà tutte le tue spese senza alcun problema. Quando però sceglieremo di spegnere l'applicazione o il computer per andare a dormire, i dati si svuoteranno pronti per ripartire da zero un'altra volta. Non essendoci un vero e proprio "Magazzino pesante" (Database temporale), è l'ideale per testare immediatamente ogni funzionalità in assoluta libertà e senza il rischio di alterare registri importanti!

## 🧪 Il Pannello di Controllo per le verifiche
Non c'è un'applicazione grafica bella e pronta? Nessun problema! Abbiamo incluso uno strumento chiamato in gergo tecnico **Swagger UI**.

Senza entrare in paroloni informatici complessi, si tratta di un *telecomando virtuale* utilizzabile dal browser (il programma per navigare in internet). Tramite esso, chiunque è in grado di vedere in una schermata l'elenco di tutte le azioni possibili, premere un bottone virtuale "Esegui" (Execute) e inserire delle spese fasulle per verificare all'istante che il "cervello digitale" che abbiamo costruito funzioni alla perfezione.
