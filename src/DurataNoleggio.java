public enum DurataNoleggio {
    SETTE_GIORNI(7), QUINDICI_GIORNI(15), TRENTA_GIORNI(30);

    private final int giorni;

    DurataNoleggio(int giorni) {
        this.giorni = giorni;
    }

    public int getGiorni() {
        return giorni;
    }
}