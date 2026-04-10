# 🛠️ Comandi Utili per il Progetto Quarkus

Questo file contiene i comandi principali per gestire, avviare e testare l'applicazione per la gestione delle spese.

---

## 🚀 Avvio dell'Applicazione (Dev Mode)
Per avviare il server in modalità sviluppo (con ricaricamento automatico delle modifiche):

**Comando:**
```powershell
.\mvnw.cmd quarkus:dev
```
*   **Indirizzo API:** `http://localhost:8080`
*   **Swagger UI (Test visivo):** [http://localhost:8080/q/swagger-ui/](http://localhost:8080/q/swagger-ui/)
*   **Quarkus Dev UI:** [http://localhost:8080/q/dev/](http://localhost:8080/q/dev/)

---

## 🧪 Test Automatici
Per eseguire la batteria di test (quella che abbiamo creato per verificare la validazione):

**Comando:**
```powershell
.\mvnw.cmd test
```
*   *Nota: I test possono essere eseguiti anche mentre il server è spento o mentre è già attivo in un altro terminale.*

---

## 📦 Creazione del Pacchetto (Build)
Se vuoi creare il file compilato (.jar) pronto per essere distribuito:

**Comando:**
```powershell
.\mvnw.cmd package
```
*Il file verrà generato nella cartella `target/`.*

---

## 🧹 Pulizia del Progetto
Se riscontri strani errori e vuoi "pulire" i file temporanei della compilazione:

**Comando:**
```powershell
.\mvnw.cmd clean
```

---

## ➕ Aggiungere Nuove Funzionalità (Estensioni)
Se vuoi aggiungere nuovi moduli (es. database, sicurezza, ecc.):

**Comando:**
```powershell
.\mvnw.cmd quarkus:add-extension -Dextensions="nome-estensione"
```

---

### 💡 Consigli Utili
- **Hot Reload:** Con `quarkus:dev` attivo, non serve riavviare il terminale quando modifichi il codice Java. Basta salvare il file e aggiornare la pagina nel browser!
- **Terminali separati:** Ti consiglio di tenere un terminale per `quarkus:dev` (sempre acceso) e usarne un altro per lanciare i comandi `test` o `clean` quando ne hai bisogno.
