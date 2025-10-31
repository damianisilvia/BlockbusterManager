import java.time.LocalDate;

public class Noleggio {
    private Cliente cliente;
    private Film film;
    private LocalDate dataInizio;
    private DurataNoleggio durata;

    // Costruttore
    public Noleggio(Cliente cliente, Film film, LocalDate dataInizio, DurataNoleggio durata) {
        if (!film.isDisponibile()) {
            throw new IllegalArgumentException("Il film non è disponibile per il noleggio!");
        }

        this.cliente = cliente;
        this.film = film;
        this.dataInizio = dataInizio;
        this.durata = durata;
        film.setDisponibile(false); // Il film ora non è disponibile
    }
    // Metodo getFilm() per restituire il film associato al noleggio
    public Film getFilm() {
        return film;
    }
    // Metodo per calcolare la data di fine noleggio
    public LocalDate getDataFine() {
        return CalcolatoreDataFineNoleggio.calcolaDataFine(dataInizio, durata.getGiorni());
    }

    @Override
    public String toString() {
        return "Noleggio: " + film.getTitolo() + " - Cliente: " + cliente.toString() +
                " - Inizio: " + dataInizio + " - Fine: " + getDataFine();
    }
}
