package main.java.com.warehouse.template;

import main.resources.Autore;

@Autore (
    nome = "Riccardo Padoan", 
    data = "2026-12-08", 
    descrizione = "Enum per gli stati di una missione nel magazzino"
)

public enum stato_missione {
    DA_ASSEGNARE,
    IN_CORSO,
    COMPLETATA;
}