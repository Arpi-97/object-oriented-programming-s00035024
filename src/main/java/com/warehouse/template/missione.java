package main.java.com.warehouse.template;

import main.resources.Autore;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class missione implements componente_missione {
    protected static final Logger logger = Logger.getLogger(operatore.class.getName()); // Logger per la classe missione

    private final static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Variabili utilizzate per la creazione della missione
    private final int codice;
    private tipo_missione tipoMissione;
    private final int codiceArticolo;
    private final String descrizioneArticolo;
    private final int quanitita;
    private final LocalDateTime dataCreazione;

    // Variabille utilizzate per la gestione della missione
    private final LocalDateTime dataInizio;
    private final LocalDateTime dataFine;
    private final categoria_operatore categoriaRichiesta;
    private stato_missione stato;

    public missione(int codice, tipo_missione tipoMissione, int codiceArticolo, String descrizioneArticolo, int quanitita, LocalDateTime dataCreazione, LocalDateTime dataInizio, LocalDateTime dataFine, categoria_operatore categoriaRichiesta, stato_missione stato) throws WarehouseException{
        if (tipoMissione == null) {
            logger.severe("Tentativo di creare una missione con tipoMissione nullo.");
            throw new WarehouseException("Il tipo di missione non può essere nullo.");
        }
        if (quanitita <= 0) {
            throw new WarehouseException("La quantità deve essere maggiore di zero.");
        }
        this.codice = codice;
        this.tipoMissione = tipoMissione;
        this.codiceArticolo = codiceArticolo;
        this.descrizioneArticolo = descrizioneArticolo;
        this.quanitita = quanitita;
        this.dataCreazione = LocalDateTime.now();
        this.categoriaRichiesta = categoriaRichiesta;
        this.stato = stato_missione.DA_ASSEGNARE;
    }

}
