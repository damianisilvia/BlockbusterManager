import java.time.LocalDate;

public class Cliente {
    private String codiceFiscale;
    private String nome;
    private String cognome;
    private String telefono;
    private LocalDate dataRegistrazione;
    private boolean sospeso;

    // Costruttore
    public Cliente(String codiceFiscale, String nome, String cognome, String telefono, LocalDate dataRegistrazione) {
        if (codiceFiscale == null || codiceFiscale.isEmpty()) {
            throw new IllegalArgumentException("Il codice fiscale non può essere vuoto!");
        }
        if (nome == null || nome.isEmpty() || cognome == null || cognome.isEmpty()) {
            throw new IllegalArgumentException("Nome e cognome non possono essere vuoti!");
        }
        if (telefono == null || telefono.isEmpty()) {
            throw new IllegalArgumentException("Il numero di telefono non può essere vuoto!");
        }

        this.codiceFiscale = codiceFiscale;
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
        this.dataRegistrazione = dataRegistrazione;
        this.sospeso = false;
    }

    // Getter
    public String getCodiceFiscale() { return codiceFiscale; }
    public boolean isSospeso() { return sospeso; }

    // Setter
    public void setSospeso(boolean status) { this.sospeso = status; }

    // Metodo equals() per confrontare clienti in base al codice fiscale
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente cliente = (Cliente) obj;
        return codiceFiscale.equals(cliente.codiceFiscale);
    }

    // Metodo toString() per stampare i dati del cliente
    @Override
    public String toString() {
        return nome + " " + cognome + " (" + codiceFiscale + ") - " + (sospeso ? "Sospeso" : "Attivo");
    }
}
