public class Film {
    private String titolo;
    private String regista;
    private int annoPubblicazione;
    private boolean disponibile;

    // Costruttore con validazione
    public Film(String titolo, String regista, int annoPubblicazione) {
        if (titolo == null || titolo.isEmpty()) {
            throw new IllegalArgumentException("Il titolo del film non può essere vuoto");
        }
        if (regista == null || regista.isEmpty()) {
            throw new IllegalArgumentException("Il nome del regista non può essere vuoto");
        }
        if (annoPubblicazione < 1888) { // Il primo film della storia è del 1888
            throw new IllegalArgumentException("Anno di pubblicazione non valido!");
        }

        this.titolo = titolo;
        this.regista = regista;
        this.annoPubblicazione = annoPubblicazione;
        this.disponibile = true;
    }

    // Getter
    public String getTitolo() {
        return titolo;
    }

    public boolean isDisponibile() {
        return disponibile;
    }

    // Setter - mutatore
    public void setDisponibile(boolean stato) {
        this.disponibile = stato;
    }

    // Metodo equals() per confrontare i film in base al titolo
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Film film = (Film) obj;
        return titolo.equalsIgnoreCase(film.titolo); // Ignora maiuscole/minuscole nel confronto
    }

    // Metodo toString() per stampare i dati del film
    @Override
    public String toString() {
        return titolo + " di " + regista + " (" + annoPubblicazione + ") - "
                + (disponibile ? "Disponibile" : "Non disponibile");
    }
}
