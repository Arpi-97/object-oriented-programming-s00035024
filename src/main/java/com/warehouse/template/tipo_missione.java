package main.java.com.warehouse.template;

import main.resources.Autore;

/**
 * Ogetto: tipo_missione
 * Descrizione: Enum per i tipi di missione nel magazzino
 * Contiene legame diretto per tipo missione e categoria operatore che può eseguirla
 * Presente metodo per verificare se una categoria operatore può eseguire una determinata missione
 */
@Autore (
    nome = "Riccardo Padoan", 
    data = "2026-12-08", 
    descrizione = "Enum per i tipi di missione nel magazzino"
)

public enum tipo_missione {
    RICEVIMENTO("Scarico merci da baia", categoria_operatore.RICEVITORE),
    ALLOCAZIONE("Spostamento merci in scafalatura", categoria_operatore.CARRELISTA),
    PRELIEVO("Prelievo merci per esecuzione missione", categoria_operatore.PICKERISTA);

    private final String descrizioneMissione;
    private final categoria_operatore categoriaOperatorePermessa;

    tipo_missione(String descrizioneMissione, categoria_operatore categoriaOperatorePermessa) {
        this.descrizioneMissione = descrizioneMissione;
        this.categoriaOperatorePermessa = categoriaOperatorePermessa;
    }

    public String getDescrizioneMissione() {
        return descrizioneMissione;
    }

    public categoria_operatore getCategoriaOperatorePermessa() {
        return categoriaOperatorePermessa;
    }

    public boolean isCategoriaOperatorePermesso(categoria_operatore categoria) {
        return categoria != null && categoria.equals(categoriaOperatorePermessa);
    }
    
}
