package main.java.com.warehouse.template;

import main.resources.Autore;
import java.util.logging.Logger;

public abstract class operatore {
    protected static final Logger logger = Logger.getLogger(operatore.class.getName()); // Logger per la classe operatore

    private final int matricola;
    private final String nome;
    private final categoria_operatore categoria;

    protected operatore(int matricola, String nome, categoria_operatore categoria) {
        this.matricola = matricola;
        this.nome = nome;
        this.categoria = categoria;
    }

    public final void eseguiMissione(missione missione) throws WarehouseException{
        if (missione == null) {
            logger.severe("Tentativo di eseguire una missione nulla.");
            //throw new WarehouseException("La missione non può essere nulla.");
        }

        //logger.info() -> String.fomat("[Matricola %s - Nome $s] Ho avviato missione %s]", matricola, nome, missione.getCodice());
    }
}
