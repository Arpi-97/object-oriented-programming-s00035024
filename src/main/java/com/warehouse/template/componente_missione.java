package main.java.com.warehouse.template;

import main.resources.Autore;

public interface componente_missione {
    int getCodice();
    String getDescrizione();
    categoria_operatore getCategoriaRichiesta();
    stato_missione getStato();
}

