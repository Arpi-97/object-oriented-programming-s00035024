package main.java.com.warehouse.template;

import main.resources.Autore;

@Autore (
    nome = "Riccardo Padoan", 
    data = "2026-12-08", 
    descrizione = "Enum per le categorie di operatore nel magazzino"
)

public enum categoria_operatore {
    RICEVITORE,
    CARRELISTA,
    PICKERISTA;
}
