package main.resources;

public @interface Autore {
    String nome();
    String matricola() default "s00035024";
    String data();
    String descrizione() default "";
    String versione() default "1.0";
}