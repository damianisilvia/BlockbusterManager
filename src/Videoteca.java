

import java.time.LocalDate;



public class Videoteca {
    private Cliente[] clienti = new Cliente[100];// Array per i clienti
    private Film[] films = new Film[100]; // Array per i film
    private Noleggio[] noleggi = new Noleggio[100]; //array per i noleggi
    private int clientiCount=0; //contatore per i clienti
    private int filmCount = 0; // contatore per i film
    private int noleggiCount = 0; //contatore per i noleggi


    //Aggiunge un nuovo cliente alla videoteca
    public void aggiungiCliente(Cliente cliente){ clienti[clientiCount++] = cliente; }

    // Aggiunge un nuovo libro alla videoteca
    public void aggiungiFilm ( Film film){ films[filmCount++] = film; }

    //Registra un noleggio solo se il cliente non è sospeo e il film è disponibile
    public void registraNoleggio (Cliente cliente, Film film, LocalDate dataInizio, DurataNoleggio durata ) {
        if (cliente.isSospeso()){
            System.out.println(" Il cliente " + cliente.getCodiceFiscale() +
                    " è sospeso e non può prendere film in noleggio.");
            return;
        }
        if(!film.isDisponibile()){
            System.out.println(" Il film \"" + film.getTitolo () + "\" non è disponibile.");
            return;
        }

        noleggi[noleggiCount++] = new Noleggio(cliente, film, dataInizio, durata);
        System.out.println(" Noleggio registrato: " +film.getTitolo() + " a " + cliente.getCodiceFiscale());
    }

        //Restituzione di un film

    public void restituisciFilm (Film film) {
        for (int i = 0; i < noleggiCount; i++){
            if(noleggi[i].getFilm().equals(film)){
                film.setDisponibile(true);
                System.out.println("Il film \"" + film.getTitolo() + "\" è stato restituito." );
                return;
            }

        }
        System.out.println(" Questo film non risulta in prestito.");
    }

    //Stampa tutti i clienti della videoteca

    public void stampaElencoClienti() {
        System.out.println("\n Elenco clienti: ");
        for (int i = 0; i < clientiCount; i++){
            System.out.println(clienti[i]);
        }
    }

    //  Stampa solo i libri disponibili
    public void stampaElencoFilmDisponibili() {
        System.out.println("\n Film Disponibili:");
        for (int i = 0; i < filmCount; i++) {
            if (films[i].isDisponibile()) {
                System.out.println(films[i]);
            }
        }
    }

    // Cerca un cliente per codice fiscale
    public Cliente cercaCliente(String codiceFiscale) {
        for (int i = 0; i < clientiCount; i++) {
            if (clienti[i].getCodiceFiscale().equals(codiceFiscale)) {
                return clienti[i];
            }
        }
        return null;
    }

    // Cerca un film per titolo
    public Film cercaLibro(String titolo) {
        for (int i = 0; i < filmCount; i++) {
            if (films[i].getTitolo().equalsIgnoreCase(titolo)) {
                return films[i];
            }
        }
        return null;
    }
}














